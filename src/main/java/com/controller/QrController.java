package com.controller;

import com.model.QrGenerator;
import com.model.QrRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/** {@code POST /qr} with {@code {"urlToEmbed": "..."}} returns a 512x512 PNG QR code. */
@RestController
public class QrController {

    private static final Logger log = LoggerFactory.getLogger(QrController.class);
    private static final int QR_SIZE = 512;

    @PostMapping("/qr")
    public ResponseEntity<byte[]> handleRequest(@RequestBody QrRequest qrRequest) {
        String urlToEmbed = qrRequest == null ? null : qrRequest.urlToEmbed();
        if (urlToEmbed == null || urlToEmbed.isBlank()) {
            log.warn("Rejected QR request without urlToEmbed");
            return ResponseEntity.badRequest().build();
        }
        log.info("Generating QR image for {}", urlToEmbed);
        try {
            byte[] png = QrGenerator.generateQR(urlToEmbed, QR_SIZE, QR_SIZE);
            return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(png);
        } catch (Exception e) {
            log.error("Failed to generate QR image for {}", urlToEmbed, e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
