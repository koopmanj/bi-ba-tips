package com.example.tipsreachability.service;

import com.example.tipsreachability.entity.BankDirectory;
import com.example.tipsreachability.repository.BankDirectoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BicLookupService {

    private final BankDirectoryRepository bankDirectoryRepository;

    @Cacheable(value = "bicLookup", key = "#country + '-' + #bankCode")
    public Optional<String> lookupBic(String country, String bankCode) {
        log.debug("Looking up BIC for country={}, bankCode={}", country, bankCode);

        return bankDirectoryRepository.findByCountryAndBankCode(country, bankCode)
            .map(BankDirectory::getBic);
    }
}
