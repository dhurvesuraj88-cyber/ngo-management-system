package com.ngo.donation.report;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.ngo.donation.dto.response.DonationReportResponse;
import com.ngo.donation.dto.response.ReportRow;
import com.ngo.donation.pdf.PdfTextWriter;

/**
 * Renders a {@link DonationReportResponse} into Excel, CSV, or PDF
 * bytes. All three formats show the same content: report type and
 * date range, a group/count/amount table, and a grand total row.
 */
@Component
public class DonationReportExporter {

    public byte[] exportToExcel(DonationReportResponse report) {

        try (Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet("Donation Report");

            Font boldFont = workbook.createFont();
            boldFont.setBold(true);
            CellStyle boldStyle = workbook.createCellStyle();
            boldStyle.setFont(boldFont);

            int rowIdx = 0;

            Row titleRow = sheet.createRow(rowIdx++);
            titleRow.createCell(0).setCellValue("Donation Report - " + report.getReportType());

            Row periodRow = sheet.createRow(rowIdx++);
            periodRow.createCell(0).setCellValue("Period: " + report.getFromDate() + " to " + report.getToDate());

            rowIdx++; // blank line

            Row headerRow = sheet.createRow(rowIdx++);
            writeStyledCell(headerRow, 0, "Group", boldStyle);
            writeStyledCell(headerRow, 1, "Donation Count", boldStyle);
            writeStyledCell(headerRow, 2, "Total Amount", boldStyle);

            for (ReportRow row : report.getRows()) {
                Row dataRow = sheet.createRow(rowIdx++);
                dataRow.createCell(0).setCellValue(row.getLabel());
                dataRow.createCell(1).setCellValue(row.getDonationCount());
                dataRow.createCell(2).setCellValue(row.getTotalAmount().doubleValue());
            }

            Row totalRow = sheet.createRow(rowIdx++);
            writeStyledCell(totalRow, 0, "Grand Total", boldStyle);
            writeStyledCell(totalRow, 1, String.valueOf(report.getGrandTotalCount()), boldStyle);
            writeStyledCell(totalRow, 2, report.getGrandTotalAmount().toString(), boldStyle);

            for (int i = 0; i < 3; i++) {
                sheet.autoSizeColumn(i);
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            return out.toByteArray();

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to generate Excel report.", e);
        }
    }

    private void writeStyledCell(Row row, int col, String value, CellStyle style) {
        Cell cell = row.createCell(col);
        cell.setCellValue(value);
        cell.setCellStyle(style);
    }

    public byte[] exportToCsv(DonationReportResponse report) {

        StringBuilder sb = new StringBuilder();
        sb.append("Donation Report - ").append(report.getReportType()).append('\n');
        sb.append("Period: ").append(report.getFromDate()).append(" to ").append(report.getToDate()).append("\n\n");
        sb.append("Group,Donation Count,Total Amount\n");

        for (ReportRow row : report.getRows()) {
            sb.append(csvEscape(row.getLabel())).append(',')
                    .append(row.getDonationCount()).append(',')
                    .append(row.getTotalAmount()).append('\n');
        }

        sb.append("Grand Total,")
                .append(report.getGrandTotalCount()).append(',')
                .append(report.getGrandTotalAmount()).append('\n');

        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String csvEscape(String value) {

        if (value == null) {
            return "";
        }

        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }

        return value;
    }

    public byte[] exportToPdf(DonationReportResponse report) {

        try (PDDocument document = new PDDocument()) {

            try (PdfTextWriter writer = new PdfTextWriter(document)) {

                writer.title("Donation Report - " + report.getReportType())
                        .paragraph("Period: " + report.getFromDate() + " to " + report.getToDate())
                        .blankLine()
                        .tableHeaderRow("Group", "Donation Count", "Total Amount")
                        .divider();

                for (ReportRow row : report.getRows()) {
                    writer.tableRow(row.getLabel(), String.valueOf(row.getDonationCount()), row.getTotalAmount().toString());
                }

                writer.divider()
                        .tableHeaderRow("Grand Total", String.valueOf(report.getGrandTotalCount()),
                                report.getGrandTotalAmount().toString());
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            document.save(out);
            return out.toByteArray();

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to generate PDF report.", e);
        }
    }
}
