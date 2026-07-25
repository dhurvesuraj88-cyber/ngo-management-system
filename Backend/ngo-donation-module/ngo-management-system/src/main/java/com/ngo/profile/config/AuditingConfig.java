package com.ngo.profile.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

/**
 * Enables Spring Data JPA auditing for the module and supplies the
 * current auditor (acting user) used to populate {@code createdBy}
 * and {@code updatedBy} fields on {@link com.ngo.profile.entity.BaseEntity}.
 *
 * <p>This module does not depend on Spring Security. The {@link AuditorAware}
 * bean below currently resolves to a fixed system auditor. When an
 * authentication/authorization mechanism (e.g. Spring Security, a gateway-
 * supplied header, or a JWT filter) is introduced at the platform level,
 * only this bean needs to change to resolve the real acting user — no
 * entity, repository, or service code depends on how the auditor is
 * determined.</p>
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditingConfig {

    private static final String SYSTEM_AUDITOR = "system";

    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> Optional.of(SYSTEM_AUDITOR);
    }
}
