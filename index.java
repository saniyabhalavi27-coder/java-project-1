import java.util.Scanner;

class Stopwatch {
    private long startTime;
    private long elapsedTime;
    private boolean isRunning;

    // Start the stopwatch
    public void start() {
        if (!isRunning) {
            startTime = System.currentTimeMillis();
            isRunning = true;
            System.out.println("Stopwatch Started...");
        } else {
            System.out.println("Stopwatch is already running.");
        }
    }

    // Stop the stopwatch
    public void stop() {
        if (isRunning) {
            elapsedTime += System.currentTimeMillis() - startTime;
            isRunning = false;
            System.out.println("Stopwatch Stopped...");
        } else {
            System.out.println("Stopwatch is not running.");
        }
    }

    // Reset the stopwatch
    public void reset() {
        startTime = 0;
        elapsedTime = 0;
        isRunning = false;
        System.out.println("Stopwatch Reset.");
    }

    // Get elapsed time
    public long getElapsedTime() {
        if (isRunning) {
            return (System.currentTimeMillis() - startTime) + elapsedTime;
        } else {
            return elapsedTime;
        }
    }
}

public class StopwatchApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stopwatch sw = new Stopwatch();

        int choice;

        do {
            System.out.println("\n===== DIGITAL STOPWATCH =====");
            System.out.println("1. Start");
            System.out.println("2. Stop");
            System.out.println("3. Reset");
            System.out.println("4. Display Time");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sw.start();
                    break;

                case 2:
                    sw.stop();
                    break;

                case 3:
                    sw.reset();
                    break;

                case 4:
                    System.out.println("Elapsed Time: " + sw.getElapsedTime() + " ms");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}