package com.example.tipsreachability.repository;

import com.example.tipsreachability.entity.TipsDirectory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface TipsDirectoryRepository extends JpaRepository<TipsDirectory, Long> {

    Optional<TipsDirectory> findByBic(String bic);

    @Query("SELECT t FROM TipsDirectory t WHERE t.bic = :bic " +
           "AND (t.validFrom IS NULL OR t.validFrom <= :date) " +
           "AND (t.validTo IS NULL OR t.validTo >= :date)")
    Optional<TipsDirectory> findByBicAndValidDate(@Param("bic") String bic, @Param("date") LocalDate date);
}
