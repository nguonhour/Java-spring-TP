import java.io.IOException;

public class HitMe extends Thread {
    public static void main(String[] args) {
        System.out.println(" \n");
        Thread thread = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("Hit Me!");
                    Thread.sleep(1000); // Pause for 1 second
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                // or
                // break;
            }
        });
        thread.setDaemon(true); // Set as a daemon thread
        thread.start();
        try {
            System.in.read(); // Wait for user input to terminate
        } catch (IOException e) {
            e.printStackTrace();
        }
        thread.interrupt();
        System.out.println("Thanks you!");
    }
}
