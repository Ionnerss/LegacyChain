package legacychain.wallet;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.security.PublicKey;

public class AddressUtilTest {
    @Test
    void testSamePublicKeyProducesSameAddress() {
        Wallet w = new Wallet();
        PublicKey pk = w.getPublicKey();

        String first = AddressUtil.deriveAddress(pk), second = AddressUtil.deriveAddress(pk);
        assertEquals(first, second);
    }

    @Test
    void testDiffPublicKeyProducesDiffAddress() {
        Wallet w1 = new Wallet(), w2 = new Wallet();
        PublicKey pk1 = w1.getPublicKey(), pk2 = w2.getPublicKey();

        String first = AddressUtil.deriveAddress(pk1), second = AddressUtil.deriveAddress(pk2);
        assertNotEquals(first, second);
    }

    @Test
    void testNullPublicKeyRejected() { // null parameter check 
        assertThrows(IllegalArgumentException.class, () -> { AddressUtil.deriveAddress(null); });
    }

    @Test
    void testUnencodablePublicKeyRejected() { // edge case
        class TestPK implements PublicKey {
            public String getAlgorithm() { return "Ed25519"; }
            public String getFormat() { return "X.509"; }
            public byte[] getEncoded() { return null; }
        }

        TestPK tpk =  new TestPK();
        assertThrows(IllegalArgumentException.class, () -> { AddressUtil.deriveAddress(tpk); });
    }

    @Test
    void testEmptyEncodedPublicKeyRejected() { // bytes array check
        class TestPK implements PublicKey {
            public String getAlgorithm() { return "Ed25519"; }
            public String getFormat() { return "X.509"; }
            public byte[] getEncoded() { return new byte[] {}; } // some random length empty array
        }

        TestPK tpk = new TestPK();
        assertThrows(IllegalArgumentException.class, () -> { AddressUtil.deriveAddress(tpk); });
    }

    @Test
    void testAddressFormat() {
        Wallet w = new Wallet();
        PublicKey pk = w.getPublicKey();
        String address = AddressUtil.deriveAddress(pk);

        assertEquals("LC", Character.toString(address.charAt(0)) + Character.toString(address.charAt(1)));
        assertEquals(66, address.length());
        
        for (char c : address.substring(2).toCharArray()) {
            assertTrue(Character.digit(c, 16) >= 0);
        }
    }
}