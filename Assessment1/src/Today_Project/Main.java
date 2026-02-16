package Today_Project;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LogManager manager = new LogManager();

        while (true) {
            System.out.println("\n1.Add Log");
            System.out.println("2.Get Logs by Account");
            System.out.println("3.Recent N Logs");
            System.out.println("4.Detect Suspicious Activity");
            System.out.println("5.Search by Action");
            System.out.println("6.Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Account Number: ");
                    String acc = sc.next();

                    System.out.println("Action Types: DEPOSIT, WITHDRAW, TRANSFER, LOGIN, FAILED_LOGIN");
                    ActionType action = ActionType.valueOf(sc.next().toUpperCase());

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    System.out.println("Status: SUCCESS or FAILED");
                    Status status = Status.valueOf(sc.next().toUpperCase());

                    LogEntry log = new LogEntry(acc, action, amt, status);
                    manager.addLog(log);

                    System.out.println("Log Added!");
                    break;

                case 2:
                    System.out.print("Enter Account: ");
                    String a = sc.next();
                    System.out.println(manager.getLogsByAccount(a));
                    break;

                case 3:
                    System.out.print("Enter N: ");
                    int n = sc.nextInt();
                    System.out.println(manager.getRecentLogs(n));
                    break;

                case 4:
                    System.out.println(manager.detectSuspicious());
                    break;

                case 5:
                    System.out.print("Enter Action Type: ");
                    ActionType t = ActionType.valueOf(sc.next().toUpperCase());
                    System.out.println(manager.getLogsByAction(t));
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
