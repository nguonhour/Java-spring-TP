import java.util.Scanner;
import java.util.Random;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

public class BrainTest {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "! Welcome to BrainTest - Math Exercise!");

        Random rand = new Random();
        int maxQuestions = 10;
        int correct = 0;
        int wrong = 0;
        AtomicBoolean timeup = new AtomicBoolean(false);

        String[] operations = { "+", "-", "*", "/" };

        for (int i = 0; i < maxQuestions; i++) {
            // Generate random numbers
            int num1 = rand.nextInt(20) + 1; // 1-20
            int num2 = rand.nextInt(20) + 1; // 1-20
            String operation = operations[rand.nextInt(4)];

            int correctAnswer = 0;
            String question = "";

            // Calculate correct answer based on operation
            switch (operation) {
                case "+":
                    correctAnswer = num1 + num2;
                    question = num1 + " + " + num2;
                    break;
                case "-":
                    correctAnswer = num1 - num2;
                    question = num1 + " - " + num2;
                    break;
                case "*":
                    correctAnswer = num1 * num2;
                    question = num1 + " × " + num2;
                    break;
                case "/":
                    // Make sure division is exact
                    num1 = num1 * num2; // Make num1 divisible by num2
                    correctAnswer = num1 / num2;
                    question = num1 + " ÷ " + num2;
                    break;
            }

            System.out.println("\nQuestion " + (i + 1) + ": " + question + " = ?");
            System.out.print("Your answer: ");

            timeup.set(false);
            final int questionNum = i + 1;
            Thread timer = new Thread(() -> {
                try {
                    Thread.sleep(10000); // 10 seconds per question
                    if (!timeup.get()) {
                        System.out.println("\n⏰ Time's up for question " + questionNum + "!");
                        timeup.set(true);
                    }
                } catch (InterruptedException e) {
                    // Timer interrupted
                }
            });
            timer.start();

            try {
                int userAnswer = sc.nextInt();
                timeup.set(true); // Stop timer
                timer.interrupt();

                if (userAnswer == correctAnswer) {
                    System.out.println("✅ Correct!");
                    correct++;
                } else {
                    System.out.println("❌ Wrong! The correct answer is " + correctAnswer);
                    wrong++;
                }
            } catch (Exception e) {
                System.out.println("❌ Invalid input!");
                wrong++;
                sc.nextLine(); // Clear buffer
            }
        }
        System.out.println("\n╔════════════════════════════╗");
        System.out.println("║       FINAL RESULT         ║");
        System.out.println("╚════════════════════════════╝");
        System.out.println("Player Name: " + name);
        System.out.println("Correct answers: " + correct + "/" + maxQuestions);
        System.out.println("Wrong answers: " + wrong);
        System.out.println("Score: " + (correct * 10) + " points");

        if (correct < 3)
            System.out.println("🧒 Baby brain - Keep practicing!");
        else if (correct < 7)
            System.out.println("🧠 Smart brain - Good job!");
        else
            System.out.println("👑 Master brain - Excellent!");

        sc.close();
    }

}
