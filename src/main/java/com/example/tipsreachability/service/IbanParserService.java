package com.example.tipsreachability.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class IbanParserService {

    // Country-specific rules for extracting bank identifier from IBAN
    // Key: country code, Value: [startIndex (0-based), endIndex (exclusive)]
    private static final Map<String, int[]> BANK_CODE_RULES = Map.ofEntries(
        Map.entry("DE", new int[]{4, 12}),  // Germany: positions 5-12 (8 digits)
        Map.entry("NL", new int[]{4, 8}),   // Netherlands: positions 5-8 (4 chars)
        Map.entry("FR", new int[]{4, 9}),   // France: positions 5-9 (5 digits)
        Map.entry("ES", new int[]{4, 8}),   // Spain: positions 5-8 (4 digits)
        Map.entry("IT", new int[]{5, 10}),  // Italy: positions 6-10 (5 digits, after check char)
        Map.entry("BE", new int[]{4, 7}),   // Belgium: positions 5-7 (3 digits)
        Map.entry("AT", new int[]{4, 9}),   // Austria: positions 5-9 (5 digits)
        Map.entry("PT", new int[]{4, 8}),   // Portugal: positions 5-8 (4 digits)
        Map.entry("FI", new int[]{4, 7}),   // Finland: positions 5-7 (3 digits)
        Map.entry("IE", new int[]{4, 8}),   // Ireland: positions 5-8 (4 chars)
        Map.entry("LU", new int[]{4, 7}),   // Luxembourg: positions 5-7 (3 digits)
        Map.entry("GR", new int[]{4, 7}),   // Greece: positions 5-7 (3 digits)
        Map.entry("SK", new int[]{4, 8}),   // Slovakia: positions 5-8 (4 digits)
        Map.entry("SI", new int[]{4, 9}),   // Slovenia: positions 5-9 (5 digits)
        Map.entry("EE", new int[]{4, 6}),   // Estonia: positions 5-6 (2 digits)
        Map.entry("LV", new int[]{4, 8}),   // Latvia: positions 5-8 (4 chars)
        Map.entry("LT", new int[]{4, 9}),   // Lithuania: positions 5-9 (5 digits)
        Map.entry("MT", new int[]{4, 8}),   // Malta: positions 5-8 (4 chars)
        Map.entry("CY", new int[]{4, 7})    // Cyprus: positions 5-7 (3 digits)
    );

    // Default rule: positions 5-8 (4 characters)
    private static final int[] DEFAULT_RULE = new int[]{4, 8};

    public record ParsedIban(String countryCode, String checkDigits, String bankCode, String accountNumber) {}

    public ParsedIban parse(String iban) {
        if (iban == null || iban.length() < 5) {
            throw new IllegalArgumentException("Invalid IBAN: too short");
        }

        String normalizedIban = iban.toUpperCase().replaceAll("\\s", "");

        String countryCode = normalizedIban.substring(0, 2);
        String checkDigits = normalizedIban.substring(2, 4);

        int[] rule = BANK_CODE_RULES.getOrDefault(countryCode, DEFAULT_RULE);
        int startIdx = rule[0];
        int endIdx = Math.min(rule[1], normalizedIban.length());

        if (startIdx >= normalizedIban.length()) {
            throw new IllegalArgumentException("Invalid IBAN: cannot extract bank code");
        }

        String bankCode = normalizedIban.substring(startIdx, endIdx);
        String accountNumber = endIdx < normalizedIban.length()
            ? normalizedIban.substring(endIdx)
            : "";

        return new ParsedIban(countryCode, checkDigits, bankCode, accountNumber);
    }

    public String extractCountryCode(String iban) {
        return parse(iban).countryCode();
    }

    public String extractBankCode(String iban) {
        return parse(iban).bankCode();
    }
}
