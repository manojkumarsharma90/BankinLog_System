package projectbanking;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LogManager manager =
                new LogManager(new BasicSuspiciousDetector());

        while (true) {

            System.out.println("\n1. Add Log");
            System.out.println("2. Get Logs by Account");
            System.out.println("3. Get Recent Logs");
            System.out.println("4. Detect Suspicious Activity");
            System.out.println("5. Search by Action Type");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Account Number: ");
                    String acc = sc.next();

                    System.out.print("Action Type: ");
                    ActionType type =
                            ActionType.valueOf(sc.next().toUpperCase());

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    System.out.print("Status: ");
                    Status status =
                            Status.valueOf(sc.next().toUpperCase());

                    LogEntry log =
                            new LogEntry(acc, type, amt, status);

                    manager.addLog(log);
                    System.out.println("Log Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Account: ");
                    String account = sc.next();
                    manager.getLogsByAccount(account)
                            .forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter N: ");
                    int n = sc.nextInt();
                    manager.getRecentLogs(n)
                            .forEach(System.out::println);
                    break;

                case 4:
                    manager.detectSuspicious()
                            .forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Enter Action Type: ");
                    ActionType at =
                            ActionType.valueOf(sc.next().toUpperCase());
                    manager.searchByAction(at)
                            .forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

