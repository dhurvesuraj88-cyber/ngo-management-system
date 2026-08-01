package com.ngo.donation.pdf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.format.DateTimeFormatter;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.stereotype.Component;

import com.ngo.donation.entity.Donation;
import com.ngo.profile.entity.Ngo;

/**
 * Renders the three donation documents (receipt, 80G receipt,
 * certificate) as PDF byte arrays using Apache PDFBox directly — no
 * external template engine, consistent with this project's plain,
 * dependency-light style elsewhere.
 */
@Component
public class DonationDocumentPdfGenerator {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    public byte[] generateReceiptPdf(Ngo ngo, Donation donation, String receiptNumber, java.time.LocalDate issueDate) {

        try (PDDocument document = new PDDocument()) {

            try (PdfTextWriter writer = new PdfTextWriter(document)) {

                writer.title(ngo.getNgoName())
                        .paragraph(ngo.getAddress() + ", " + ngo.getCity() + ", " + ngo.getState() + " - " + ngo.getPincode())
                        .blankLine()
                        .heading("DONATION RECEIPT")
                        .divider()
                        .labelValue("Receipt Number", receiptNumber)
                        .labelValue("Issue Date", issueDate.format(DATE_FORMAT))
                        .labelValue("Donation Number", donation.getDonationNumber())
                        .labelValue("Donation Date", donation.getDonationDate().format(DATE_FORMAT))
                        .blankLine()
                        .heading("Donor Details")
                        .labelValue("Name", donation.isAnonymous() ? "Anonymous Donor" : donation.getDonorName())
                        .labelValue("PAN", donation.isAnonymous() ? "-" : donation.getPanNumber())
                        .labelValue("Email", donation.isAnonymous() ? "-" : donation.getEmail())
                        .labelValue("Phone", donation.isAnonymous() ? "-" : donation.getPhone())
                        .blankLine()
                        .heading("Donation Details")
                        .labelValue("Amount", donation.getCurrency() + " " + donation.getAmount())
                        .labelValue("Purpose", donation.getPurpose())
                        .labelValue("Category", donation.getCategory().name())
                        .labelValue("Campaign", donation.getCampaign() != null
                                ? donation.getCampaign().getCampaignName()
                                : "-")
                        .labelValue("Mode", donation.getMode().name())
                        .blankLine()
                        .paragraph("This receipt acknowledges the above donation with gratitude.");
            }

            return toBytes(document);

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to generate donation receipt PDF.", e);
        }
    }

    public byte[] generate80GReceiptPdf(Ngo ngo,
                                        Donation donation,
                                        String receiptNumber,
                                        java.time.LocalDate issueDate,
                                        String donorPan,
                                        String organizationPan,
                                        String registration80GNumber) {

        try (PDDocument document = new PDDocument()) {

            try (PdfTextWriter writer = new PdfTextWriter(document)) {

                writer.title(ngo.getNgoName())
                        .paragraph(ngo.getAddress() + ", " + ngo.getCity() + ", " + ngo.getState() + " - " + ngo.getPincode())
                        .blankLine()
                        .heading("80G TAX EXEMPTION RECEIPT")
                        .divider()
                        .labelValue("Receipt Number", receiptNumber)
                        .labelValue("Issue Date", issueDate.format(DATE_FORMAT))
                        .labelValue("80G Registration Number", registration80GNumber)
                        .labelValue("Organization PAN", organizationPan)
                        .blankLine()
                        .heading("Donor Details")
                        .labelValue("Name", donation.isAnonymous() ? "Anonymous Donor" : donation.getDonorName())
                        .labelValue("Donor PAN", donorPan)
                        .blankLine()
                        .heading("Donation Details")
                        .labelValue("Donation Number", donation.getDonationNumber())
                        .labelValue("Donation Date", donation.getDonationDate().format(DATE_FORMAT))
                        .labelValue("Amount", donation.getCurrency() + " " + donation.getAmount())
                        .labelValue("Mode", donation.getMode().name())
                        .blankLine()
                        .paragraph("This donation is eligible for tax exemption under Section 80G of the")
                        .paragraph("Income Tax Act, 1961, subject to the applicable limits.");
            }

            return toBytes(document);

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to generate 80G receipt PDF.", e);
        }
    }

    public byte[] generateCertificatePdf(Ngo ngo, Donation donation, String certificateNumber, java.time.LocalDate issueDate) {

        try (PDDocument document = new PDDocument()) {

            try (PdfTextWriter writer = new PdfTextWriter(document)) {

                writer.title("Certificate of Appreciation")
                        .blankLine()
                        .heading(ngo.getNgoName())
                        .divider()
                        .blankLine()
                        .paragraph("This certificate is proudly presented to")
                        .heading(donation.isAnonymous() ? "Anonymous Donor" : donation.getDonorName())
                        .blankLine()
                        .paragraph("in recognition of a generous donation of "
                                + donation.getCurrency() + " " + donation.getAmount()
                                + " towards " + (donation.getPurpose() != null ? donation.getPurpose() : donation.getCategory().name())
                                + " made on " + donation.getDonationDate().format(DATE_FORMAT) + ".")
                        .blankLine()
                        .paragraph("We are deeply grateful for this contribution to our mission.")
                        .blankLine()
                        .labelValue("Certificate Number", certificateNumber)
                        .labelValue("Issue Date", issueDate.format(DATE_FORMAT))
                        .labelValue("Donation Number", donation.getDonationNumber());
            }

            return toBytes(document);

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to generate donation certificate PDF.", e);
        }
    }

    private byte[] toBytes(PDDocument document) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        document.save(out);
        return out.toByteArray();
    }
}
