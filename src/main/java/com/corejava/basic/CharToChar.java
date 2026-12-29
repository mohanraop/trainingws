package com.corejava.basic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

/** Decodes a Base64 (X.509 / DER) public key and writes the raw bytes to {@code oauth_public.key}. */
public class CharToChar {

    private final String data;

    public CharToChar(String data) {
        this.data = data;
    }

    private void write(Path target) throws IOException {
        Files.write(target, Base64.getDecoder().decode(data));
    }

    public static void main(String[] args) throws IOException {
        final CharToChar charToChar = new CharToChar("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAymeMBaPB24Sn4oYxM9THRUd4PrGUPlhl0n7A8ME8zsOTeacQrCu5BTzPbxC26DMgqaqLYdnQfoes+OOD5qvn2UGeJtpvFt2bcqwNSjx/W0LLWovfvb5UPGGTJGM0PZJ91ouIphIYZREYrj+IoT4vosJnzZrSgqCPRqIL1+SsC9PIl9Cw9CaCnas5j2X+5Oh3QbGnBWwLWAxa19JTTfNbkHK4+ktHZBoZT4lrDAbGCejZLv8IsgO7VjOzV9UAFcAGtKRfrGW5Zml5gvIitx+zmG3Z9Ep/t+nzKY42C3+ppDyTGaffukPZPj7CWPEXg8uldToJFCvn7KExUhFmnaSt3QIDAQAB");
        charToChar.write(Path.of("oauth_public.key"));
    }
}
