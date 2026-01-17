package com.example.tipsreachability.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Objects;

@Component
@RequiredArgsConstructor
@Slf4j
public class TipsDirectorySyncJob {

    private final CacheManager cacheManager;

    /**
     * Scheduled job to sync TIPS directory data.
     * Runs every 15 minutes.
     *
     * In a production environment, this would:
     * 1. Fetch the latest TIPS directory from ECB
     * 2. Update the local database with changes
     * 3. Invalidate caches for updated entries
     */
    @Scheduled(fixedRate = 900_000) // 15 minutes in milliseconds
    public void syncTipsDirectory() {
        log.info("Syncing TIPS directory... [started at {}]", Instant.now());

        // TODO: Implement actual sync logic:
        // 1. Fetch TIPS directory from ECB API or file download
        // 2. Parse and validate the data
        // 3. Update tips_directory table with changes
        // 4. Log statistics (added, updated, removed entries)

        // Clear caches after sync to ensure fresh data
        clearCaches();

        log.info("TIPS directory sync completed");
    }

    private void clearCaches() {
        log.debug("Clearing TIPS reachability caches");
        Objects.requireNonNull(cacheManager.getCache("tipsReachability")).clear();
        Objects.requireNonNull(cacheManager.getCache("bicLookup")).clear();
    }
}
