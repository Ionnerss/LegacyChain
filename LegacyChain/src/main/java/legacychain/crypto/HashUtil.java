package legacychain.crypto;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashUtil {
    public static String sha256(String input) {
        StringBuilder sb = new StringBuilder(); //less space usage
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
            byte[] digested = md.digest(bytes);

            for (byte b : digested) {
                int i = b & 255;

                String hex = Integer.toHexString(i);
                if (i < 16) hex = 0 + hex;

                sb.append(hex);
            }

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException();
        }
        return sb.toString();
    }

    public static String sha256(byte[] input) {
        if (input == null) throw new IllegalArgumentException("Invalid input.");

        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] digested = md.digest(input);
            for (byte b : digested) {
                int i = b & 255;

                String hex = Integer.toHexString(i);
                if (i < 16) hex = 0 + hex;

                sb.append(hex);
            }
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException();
        }
        return sb.toString();
    }
}
