package legacychain.wallet;

import java.security.PublicKey;
import legacychain.crypto.HashUtil;

public class AddressUtil {
    public static String deriveAddress(PublicKey key) {
        if (key == null) throw new IllegalArgumentException("Invalid public key.");

        byte[] bytes = key.getEncoded();
        if (bytes == null || bytes.length == 0) 
            throw new IllegalArgumentException("Invalid input.");

        return "LC" + HashUtil.sha256(bytes);
    }
}
