import java.util.Scanner;

public class Diffiehellman {
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }
    public static long power(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;
        while (exp > 0) {
            if ((exp & 1) == 1)
                result = (result * base) % mod;
            exp = exp >> 1;
            base = (base * base) % mod;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a prime number (P): ");
        int P = sc.nextInt();
        if (!isPrime(P)) {
            System.out.println("The number " + P + " is not prime. Exiting...");
            return;
        }
        System.out.print("Enter a primitive root modulo P (G): ");
        int G = sc.nextInt();
        System.out.print("Enter Alice's private key (a): ");
        int a = sc.nextInt();
        System.out.print("Enter Bob's private key (b): ");
        int b = sc.nextInt();
        long A = power(G, a, P); 
        long B = power(G, b, P);
        System.out.println("Alice's Public Key (A): " + A);
        System.out.println("Bob's Public Key (B): " + B);
        long secretA = power(B, a, P); 
        long secretB = power(A, b, P);
        System.out.println("Alice's Shared Secret: " + secretA);
        System.out.println("Bob's Shared Secret: " + secretB);
        if (secretA == secretB) {
            System.out.println("Key Exchange Successful! Shared Secret = " + secretA);
        } else {
            System.out.println("Key Exchange Failed! Secrets do not match.");
        }
    }
}
