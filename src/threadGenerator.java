// import java.util.Random;
// import java.io.IOException;
// import java.io.BufferedReader;
// import java.io.InputStreamReader;

import java.util.Scanner;

public class threadGenerator {
    public static boolean running = true;
    public static int num;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of threads: ");
        int n = sc.nextInt();
        num = n;
        sc.nextLine(); // Consume newline

        if (running) {
            try {
                for (int i = 0; i < num; i++) {
                    final int idx = i;
                    Thread t = new Thread(() -> {
                        System.out.println(idx + " ");
                    });
                    Thread.sleep(1000);
                    t.setName("Thread-" + idx);
                    t.start();
                    t.join(); // Wait for the thread to finish before starting the next one
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } else {
            System.exit(0);
        }
    }
}
