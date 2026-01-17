package com.example.tipsreachability.service;

import com.example.tipsreachability.dto.ReachabilityResponse;
import com.example.tipsreachability.entity.TipsDirectory;
import com.example.tipsreachability.repository.TipsDirectoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TipsReachabilityService {

    private final IbanParserService ibanParserService;
    private final BicLookupService bicLookupService;
    private final TipsDirectoryRepository tipsDirectoryRepository;

    public ReachabilityResponse checkReachability(String iban) {
        log.info("Checking TIPS reachability for IBAN: {}", maskIban(iban));

        // Parse IBAN to extract country code and bank code
        IbanParserService.ParsedIban parsedIban = ibanParserService.parse(iban);
        String countryCode = parsedIban.countryCode();
        String bankCode = parsedIban.bankCode();

        log.debug("Parsed IBAN - country: {}, bankCode: {}", countryCode, bankCode);

        // Lookup BIC from bank directory
        Optional<String> bicOptional = bicLookupService.lookupBic(countryCode, bankCode);

        if (bicOptional.isEmpty()) {
            log.warn("No BIC found for country={}, bankCode={}", countryCode, bankCode);
            return ReachabilityResponse.builder()
                .iban(iban)
                .bic(null)
                .tipsReachable(false)
                .participantType(null)
                .checkedAt(Instant.now())
                .build();
        }

        String bic = bicOptional.get();
        log.debug("Found BIC: {}", bic);

        // Check TIPS reachability
        TipsReachabilityResult result = checkTipsReachability(bic);

        return ReachabilityResponse.builder()
            .iban(iban)
            .bic(bic)
            .tipsReachable(result.reachable())
            .participantType(result.participantType())
            .checkedAt(Instant.now())
            .build();
    }

    @Cacheable(value = "tipsReachability", key = "#bic")
    public TipsReachabilityResult checkTipsReachability(String bic) {
        log.debug("Checking TIPS directory for BIC: {}", bic);

        // Try to find with 8-character BIC if 11-character was provided
        String bic8 = bic.length() > 8 ? bic.substring(0, 8) : bic;

        // Check for exact BIC match first
        Optional<TipsDirectory> directoryEntry = tipsDirectoryRepository
            .findByBicAndValidDate(bic, LocalDate.now());

        // If not found and BIC is 11 chars, try with 8-char version
        if (directoryEntry.isEmpty() && bic.length() == 11) {
            directoryEntry = tipsDirectoryRepository.findByBicAndValidDate(bic8, LocalDate.now());
        }

        // Also try with XXX suffix for 8-char BICs
        if (directoryEntry.isEmpty() && bic.length() == 8) {
            directoryEntry = tipsDirectoryRepository.findByBicAndValidDate(bic + "XXX", LocalDate.now());
        }

        return directoryEntry
            .map(entry -> new TipsReachabilityResult(
                entry.getReachable(),
                entry.getParticipantType()
            ))
            .orElse(new TipsReachabilityResult(false, null));
    }

    private String maskIban(String iban) {
        if (iban == null || iban.length() < 8) {
            return "****";
        }
        return iban.substring(0, 4) + "****" + iban.substring(iban.length() - 4);
    }

    public record TipsReachabilityResult(boolean reachable, String participantType) {}
}
