package com.example.tipsreachability.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "tips_directory")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TipsDirectory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bic", nullable = false, length = 11, unique = true)
    private String bic;

    @Column(name = "participant_type", length = 50)
    private String participantType;

    @Column(name = "reachable", nullable = false)
    private Boolean reachable;

    @Column(name = "valid_from")
    private LocalDate validFrom;

    @Column(name = "valid_to")
    private LocalDate validTo;

    @Column(name = "participant_name")
    private String participantName;
}
