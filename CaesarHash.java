import java.security.MessageDigest;
import java.util.Scanner;

public class CaesarHash {

    // Caesar cipher encrypt/decrypt
    public static String caesarCipher(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = shift % 26;
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char) ((c - base + shift + 26) % 26 + base);
            }
            result.append(c);
        }
        return result.toString();
    }

    // SHA-1 hashing function
    public static String sha1Hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] bytes = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String originalText = scanner.nextLine();

        System.out.print("Enter Caesar cipher shift value (integer): ");
        int shift = scanner.nextInt();
        scanner.nextLine();  // consume leftover newline

        // Step 1: Encrypt original text with Caesar cipher
        String encryptedText = caesarCipher(originalText, shift);
        System.out.println("Encrypted text: " + encryptedText);

        // Step 2: Hash the original (plaintext) text
        String originalHash = sha1Hash(originalText);
        System.out.println("Hash of original text: " + originalHash);

        // Step 3: Concatenate original hash + encrypted text
        String combined = originalHash + encryptedText;
        System.out.println("Concatenated string (hash + encrypted text): " + combined);

        // **Message received after encryption and concatenation**
        System.out.println("\nMessage is received\n");

        // --- Now, simulate recovering the data ---

        // Step 4: Extract the hash and encrypted text from combined string
        String extractedHash = combined.substring(0, 40);  // SHA-1 hash length is 40 hex chars
        String extractedEncryptedText = combined.substring(40);

        System.out.println("Extracted hash: " + extractedHash);
        System.out.println("Extracted encrypted text: " + extractedEncryptedText);

        // Step 5: Decrypt the extracted encrypted text
        String decryptedText = caesarCipher(extractedEncryptedText, -shift);
        System.out.println("Decrypted text: " + decryptedText);

        // Step 6: Hash the decrypted text
        String decryptedHash = sha1Hash(decryptedText);
        System.out.println("Hash of decrypted text: " + decryptedHash);

        // Step 7: Verify if original hash and decrypted hash are the same
        if (extractedHash.equals(decryptedHash)) {
            System.out.println("Verified: Hashes match. Data integrity confirmed.");
        } else {
            System.out.println("Not Verified: Hashes do not match. Data corrupted.");
        }

        scanner.close();
    }
}
