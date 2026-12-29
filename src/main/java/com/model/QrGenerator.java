package com.model;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Renders text as a PNG-encoded QR code using ZXing. */
public final class QrGenerator {

    private static final Logger log = LoggerFactory.getLogger(QrGenerator.class);

    private QrGenerator() {
    }

    /**
     * @param text   content to encode; must be non-empty
     * @param width  image width in pixels (positive)
     * @param height image height in pixels (positive)
     * @return the PNG bytes
     */
    public static byte[] generateQR(String text, int width, int height) throws WriterException, IOException {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be positive");
        }
        BitMatrix bitMatrix = new QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, width, height);
        var pngOutputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);
        log.debug("Generated {}x{} QR image for {}", width, height, text);
        return pngOutputStream.toByteArray();
    }
}
