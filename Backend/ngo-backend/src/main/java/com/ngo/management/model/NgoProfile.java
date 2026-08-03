package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ngo_profile_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NgoProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ngoName;
    private String registrationNo;
    private String darpanId;
    private String panNumber;
    private String gstNumber;
    private String sec12A;
    private String sec80G;
    private String fcraReg;
    private String bankName;
    private String accountNo;
    private String ifsc;
    private String branchAddress;
    private String email;
    private String phone;
    private String websiteUrl; // https://sanwaad.org
    private String crmUrl; // https://sanwaad.org/crm
}
