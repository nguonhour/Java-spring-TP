import java.util.Scanner;

public class PrimeThreads {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input start: ");
        int start = sc.nextInt();
        System.out.print("Input end: ");
        int end = sc.nextInt();

        int range = end - start + 1;
        int threadCount = (int) Math.ceil(range / 100.0);
        int primeCount = 0;

        System.out.println("Running " + threadCount + " threads.");

        for (int i = start; i <= end; i++) {
            
            final int number = i;
            Thread thread = new Thread(() -> {
                if (isPrime(number)) {
                    System.out.println(number + " is a prime number.");
                }
            });
            thread.start();

            
            try {
                thread.join(); // Wait for the thread to finish before starting the next one
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (isPrime(i)) {
                primeCount++;
            }
        }
        System.out.println("\nCount of primes = " + primeCount);
    }

    public static boolean isPrime(int num) {
        if (num <= 1)
            return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}
