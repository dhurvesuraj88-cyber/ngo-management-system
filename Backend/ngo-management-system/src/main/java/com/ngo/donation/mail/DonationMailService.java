package com.ngo.donation.mail;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import com.ngo.profile.exception.BusinessRuleViolationException;

import lombok.RequiredArgsConstructor;

/**
 * Sends donation documents (receipt, 80G receipt, certificate) as PDF
 * email attachments. Requires real SMTP credentials in
 * {@code spring.mail.*} (placeholders by default — see
 * application.properties) before this will actually deliver mail.
 */
@Component
@RequiredArgsConstructor
public class DonationMailService {

    private final JavaMailSender mailSender;

    @Value("${donation.mail.from-address}")
    private String fromAddress;

    @Value("${donation.mail.from-name}")
    private String fromName;

    public void sendPdfAttachment(String toEmail, String subject, String bodyText, String attachmentFileName, byte[] pdfBytes) {

        if (toEmail == null || toEmail.isBlank()) {
            throw new BusinessRuleViolationException(
                    "Donor email is not on file; cannot send this document by email.");
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom(fromAddress, fromName);
            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(bodyText);
            helper.addAttachment(attachmentFileName, new org.springframework.core.io.ByteArrayResource(pdfBytes));

            mailSender.send(message);

        } catch (MessagingException | java.io.UnsupportedEncodingException e) {
            throw new BusinessRuleViolationException("Failed to send email: " + subject);
        }
    }
}
