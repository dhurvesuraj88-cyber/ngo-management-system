package com.ngo.donation.pdf;

import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

/**
 * Small helper wrapping {@link PDPageContentStream} so the three
 * document generators in {@link DonationDocumentPdfGenerator} can lay
 * out a simple label/value document (title, section headings,
 * label:value rows, paragraphs) without each repeating the same
 * cursor-tracking boilerplate.
 *
 * <p>Not thread-safe and not reusable across documents — one instance
 * per PDF being built.</p>
 */
public class PdfTextWriter implements AutoCloseable {

    private static final float MARGIN_LEFT = 50f;
    private static final float MARGIN_RIGHT = 50f;
    private static final float PAGE_WIDTH = 595.28f; // A4 portrait, points
    private static final float LINE_HEIGHT = 18f;

    private final PDDocument document;
    private PDPage currentPage;
    private PDPageContentStream contentStream;
    private float cursorY;

    private final PDFont fontRegular;
    private final PDFont fontBold;

    public PdfTextWriter(PDDocument document) throws IOException {
        this.document = document;
        this.fontRegular = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        this.fontBold = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
        newPage();
    }

    private void newPage() throws IOException {

        if (contentStream != null) {
            contentStream.close();
        }

        currentPage = new PDPage(org.apache.pdfbox.pdmodel.common.PDRectangle.A4);
        document.addPage(currentPage);
        contentStream = new PDPageContentStream(document, currentPage);
        cursorY = 780f;
    }

    private void ensureSpace() throws IOException {
        if (cursorY < 60f) {
            newPage();
        }
    }

    public PdfTextWriter title(String text) throws IOException {

        ensureSpace();
        contentStream.beginText();
        contentStream.setFont(fontBold, 18);
        contentStream.newLineAtOffset(MARGIN_LEFT, cursorY);
        contentStream.showText(text);
        contentStream.endText();
        cursorY -= LINE_HEIGHT * 1.8f;
        return this;
    }

    public PdfTextWriter heading(String text) throws IOException {

        ensureSpace();
        contentStream.beginText();
        contentStream.setFont(fontBold, 12);
        contentStream.newLineAtOffset(MARGIN_LEFT, cursorY);
        contentStream.showText(text);
        contentStream.endText();
        cursorY -= LINE_HEIGHT * 1.4f;
        return this;
    }

    public PdfTextWriter labelValue(String label, String value) throws IOException {

        ensureSpace();
        String safeValue = value == null || value.isBlank() ? "-" : value;

        contentStream.beginText();
        contentStream.setFont(fontBold, 10);
        contentStream.newLineAtOffset(MARGIN_LEFT, cursorY);
        contentStream.showText(label + ":");
        contentStream.endText();

        contentStream.beginText();
        contentStream.setFont(fontRegular, 10);
        contentStream.newLineAtOffset(MARGIN_LEFT + 170, cursorY);
        contentStream.showText(safeValue);
        contentStream.endText();

        cursorY -= LINE_HEIGHT;
        return this;
    }

    public PdfTextWriter paragraph(String text) throws IOException {

        ensureSpace();
        contentStream.beginText();
        contentStream.setFont(fontRegular, 10);
        contentStream.newLineAtOffset(MARGIN_LEFT, cursorY);
        contentStream.showText(text == null ? "" : text);
        contentStream.endText();
        cursorY -= LINE_HEIGHT;
        return this;
    }

    public PdfTextWriter blankLine() {
        cursorY -= LINE_HEIGHT * 0.6f;
        return this;
    }

    /**
     * A bold 3-column header row for tabular report content — paired
     * with {@link #tableRow}.
     */
    public PdfTextWriter tableHeaderRow(String col1, String col2, String col3) throws IOException {
        return writeRow(col1, col2, col3, fontBold);
    }

    public PdfTextWriter tableRow(String col1, String col2, String col3) throws IOException {
        return writeRow(col1, col2, col3, fontRegular);
    }

    private PdfTextWriter writeRow(String col1, String col2, String col3, PDFont font) throws IOException {

        ensureSpace();

        float[] offsets = {MARGIN_LEFT, MARGIN_LEFT + 260, MARGIN_LEFT + 370};
        String[] values = {col1, col2, col3};

        for (int i = 0; i < values.length; i++) {
            contentStream.beginText();
            contentStream.setFont(font, 10);
            contentStream.newLineAtOffset(offsets[i], cursorY);
            contentStream.showText(values[i] == null ? "" : values[i]);
            contentStream.endText();
        }

        cursorY -= LINE_HEIGHT;
        return this;
    }

    public PdfTextWriter divider() throws IOException {

        ensureSpace();
        contentStream.moveTo(MARGIN_LEFT, cursorY);
        contentStream.lineTo(PAGE_WIDTH - MARGIN_RIGHT, cursorY);
        contentStream.stroke();
        cursorY -= LINE_HEIGHT * 0.8f;
        return this;
    }

    @Override
    public void close() throws IOException {
        if (contentStream != null) {
            contentStream.close();
        }
    }
}
