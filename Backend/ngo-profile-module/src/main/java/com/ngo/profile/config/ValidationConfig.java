package com.ngo.profile.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.validation.beanvalidation.MethodValidationPostProcessor;

/**
 * Central configuration for Jakarta Bean Validation across the module.
 *
 * <p>Provides two things:</p>
 * <ul>
 *     <li>A {@link MessageSource} backed by {@code messages.properties},
 *     so validation messages can be externalized and localized instead
 *     of hard-coded inside {@code @NotNull}/{@code @Size} annotations.</li>
 *     <li>A {@link MethodValidationPostProcessor} so that {@code @Validated}
 *     can be applied directly on service-layer methods/classes (e.g. to
 *     validate individual parameters such as {@code @Valid @PathVariable
 *     Long id}), not only on {@code @RequestBody} DTOs.</li>
 * </ul>
 */
@Configuration
public class ValidationConfig {

    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasenames("classpath:messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setUseCodeAsDefaultMessage(true);
        return messageSource;
    }

    @Bean
    public LocalValidatorFactoryBean getValidator() {
        LocalValidatorFactoryBean bean = new LocalValidatorFactoryBean();
        bean.setValidationMessageSource(messageSource());
        return bean;
    }

    @Bean
    public MethodValidationPostProcessor methodValidationPostProcessor() {
        MethodValidationPostProcessor processor = new MethodValidationPostProcessor();
        processor.setValidator(getValidator());
        return processor;
    }
}
