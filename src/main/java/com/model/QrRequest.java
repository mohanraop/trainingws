package com.model;

/**
 * JSON body for {@code POST /qr}: {@code {"urlToEmbed": "..."}}.
 *
 * @param urlToEmbed the text/URL to encode in the QR image
 */
public record QrRequest(String urlToEmbed) {
}
