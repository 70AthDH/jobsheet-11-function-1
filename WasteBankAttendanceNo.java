import java.util.Scanner;

public class WasteBankAttendanceNo {
    static final double PRICE_PER_KG = 3000;

    static double[] inputDeposits(int n) {
        Scanner sc = new Scanner(System.in);
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Deposit weight of customer " + (i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        for (int i = 0; i < deposits.length; i++) {
            System.out.printf("Customer %d: %.2f kg%n", i + 1, deposits[i]);
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double d : deposits) total += d;
        return total;
    }

    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int top = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[top]) top = i;
        }
        return top;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of customers: ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);

        System.out.println("\n--- Deposits ---");
        displayDeposits(deposits);

        System.out.printf("%nTotal deposits: %.2f kg%n", totalDeposits(deposits));

        System.out.println("\n--- Balance (Rp" + (int) PRICE_PER_KG + "/kg) ---");
        for (int i = 0; i < n; i++) {
            System.out.printf("Customer %d: Rp%,.0f%n", i + 1,
                    calculateBalance(deposits[i], PRICE_PER_KG));
        }

        int top = topDepositor(deposits);
        System.out.printf("%nTop depositor: Customer %d (%.2f kg)%n", top + 1, deposits[top]);
    }
}