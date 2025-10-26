import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class stopHit extends Thread {
    private static volatile boolean running = true;
    private static volatile Character currentCharacter = null;

   
    public static void main(String[] args) throws IOException {
        System.out.println(" ");

        Thread thread = new Thread(() -> {
            while (running) {
                try {
                    if (currentCharacter != null) {
                        System.out.print(currentCharacter);
                    } else {
                        System.out.print("Hit me!");
                    }
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            if (!running) {
                System.out.println("\nThanks you!");
                System.exit(0);
            }
        });

        thread.setDaemon(true); // Set as a daemon thread
        thread.start();

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Press 'q' to quit or type a character to change the message:");

        while (running) {
            String input = reader.readLine();
            if (input != null && input.length() > 0) {
                char ch = input.charAt(0);
                if (ch == 'q' || ch == 'Q') {
                    running = false;
                    System.out.println("\nThanks you!");
                } else {
                    currentCharacter = ch;
                }
            }
        }
    }

}
