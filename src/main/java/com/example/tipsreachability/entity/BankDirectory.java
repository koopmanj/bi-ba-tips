package com.example.tipsreachability.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bank_directory", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"country", "bank_code"})
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankDirectory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "country", nullable = false, length = 2)
    private String country;

    @Column(name = "bank_code", nullable = false, length = 20)
    private String bankCode;

    @Column(name = "bic", nullable = false, length = 11)
    private String bic;

    @Column(name = "bank_name")
    private String bankName;
}
