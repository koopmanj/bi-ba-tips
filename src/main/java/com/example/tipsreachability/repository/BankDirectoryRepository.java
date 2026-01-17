package com.example.tipsreachability.repository;

import com.example.tipsreachability.entity.BankDirectory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankDirectoryRepository extends JpaRepository<BankDirectory, Long> {

    Optional<BankDirectory> findByCountryAndBankCode(String country, String bankCode);
}
