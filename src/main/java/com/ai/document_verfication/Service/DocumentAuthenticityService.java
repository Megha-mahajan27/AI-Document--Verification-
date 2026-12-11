package com.ai.document_verfication.Service;



import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Service
public class DocumentAuthenticityService {

    public String generateFileHash(String filePath)
            throws IOException {

        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            try (InputStream inputStream =
                         Files.newInputStream(Paths.get(filePath))) {

                byte[] buffer = new byte[8192];

                int bytesRead;

                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    digest.update(buffer, 0, bytesRead);
                }
            }

            byte[] hashBytes = digest.digest();

            return HexFormat.of().formatHex(hashBytes);

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException(
                    "SHA-256 algorithm not available", e);
        }
    }
        public void testHash(String filePath) throws IOException {
            String hash = generateFileHash(filePath);
            System.out.println("GENERATED SHA-256 HASH: " + hash);
            System.out.println("HASH LENGTH: " + hash.length());
       
    }
}
