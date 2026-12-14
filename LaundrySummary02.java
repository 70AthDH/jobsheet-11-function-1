import java.util.Scanner;

public class LaundrySummary02{
    static String[] services;
    static int[] prices;
    static String[] days;

    static void inputData(int[][] data) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(services[i] + " - " + days[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data) {
        System.out.printf("%-14s%-10s", "Service", "Price/kg");
        for (String d : days) System.out.printf("%8s", d);
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s%-10d", services[i], prices[i]);
            for (int j = 0; j < data[i].length; j++) System.out.printf("%8d", data[i][j]);
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int w : data[serviceIndex]) total += w;
        return total;
    }

    static void displayTopService(int[][] data) {
        int top = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, top)) top = i;
        }
        System.out.println("Highest service: " + services[top]
                + " (" + totalPerService(data, top) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int best = 0;
        int bestTotal = -1;
        for (int j = 0; j < data[0].length; j++) {
            int sum = 0;
            for (int i = 0; i < data.length; i++) sum += data[i][j];
            if (sum > bestTotal) {
                bestTotal = sum;
                best = j;
            }
        }
        return best;
    }

    static void displayIncome(int[][] data) {
        long grand = 0;
        for (int i = 0; i < data.length; i++) {
            long income = (long) totalPerService(data, i) * prices[i];
            grand += income;
            System.out.printf("%-14s: Rp%,d%n", services[i], income);
        }
        System.out.printf("%-14s: Rp%,d%n", "TOTAL", grand);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of services: ");
        int nService = sc.nextInt();
        System.out.print("Number of days: ");
        int nDays = sc.nextInt();
        sc.nextLine();

        services = new String[nService];
        prices = new int[nService];
        days = new String[nDays];

        for (int i = 0; i < nService; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Price per kg for " + services[i] + ": ");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }
        for (int j = 0; j < nDays; j++) days[j] = "Day " + (j + 1);

        int[][] data = new int[nService][nDays];
        inputData(data);

        System.out.println("\n--- Laundry Data ---");
        displayTable(data);

        System.out.println();
        for (int i = 0; i < nService; i++) {
            System.out.println("Total " + services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(data);
        System.out.println("Busiest day: " + days[busiestDay(data)]);

        System.out.println("\n--- Income ---");
        displayIncome(data);
    }
}