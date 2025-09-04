import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class DESExample {
    public static void main(String[] args) throws Exception {
        // The data to encrypt
        String data = "Hello, DES!";

        // Generate a DES key (or you can specify a key manually)
        KeyGenerator keyGen = KeyGenerator.getInstance("DES");
        keyGen.init(56); // DES key size
        SecretKey secretKey = keyGen.generateKey();

        // Or use a fixed key (must be 8 bytes)
        // byte[] keyBytes = "8bytekey".getBytes();
        // SecretKey secretKey = new SecretKeySpec(keyBytes, "DES");

        // Create Cipher for DES encryption
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");

        // Encrypt
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(data.getBytes());
        String encryptedBase64 = Base64.getEncoder().encodeToString(encryptedBytes);
        System.out.println("Encrypted (Base64): " + encryptedBase64);

        // Decrypt
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedBase64));
        String decrypted = new String(decryptedBytes);
        System.out.println("Decrypted: " + decrypted);
    }
}

