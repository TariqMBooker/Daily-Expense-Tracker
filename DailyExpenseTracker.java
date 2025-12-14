import java.util.Scanner;

public class DailyExpenseTracker {

    static double addExpense(double total, double expense) {
        return total + expense;
    }

    static void printSummary(double total) {
        System.out.println("Total spent today: $" + total);
        if (total > 100) {
            System.out.println("Warning: You exceeded daily budget.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;

        System.out.println("Enter expenses (type -1 to finish):");

        while (true) {
            double expense = scanner.nextDouble();
            if (expense == -1) break;

            total = addExpense(total, expense);
        }

        printSummary(total);
        scanner.close();
    }
}