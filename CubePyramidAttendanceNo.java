import java.util.Scanner;

public class CubePyramidAttendanceNo {
    static int squareArea(int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return s * s * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    static double squarePyramidVolume(int s, int h) {
        return squareArea(s) * h / 3.0; // 3.0 avoids integer truncation
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== CUBE & SQUARE PYRAMID ===");
            System.out.println("1. Square area");
            System.out.println("2. Cube volume");
            System.out.println("3. Cube surface area");
            System.out.println("4. Square pyramid volume");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Side: ");
                int s = sc.nextInt();
                int h = 0;
                if (choice == 4) {
                    System.out.print("Height: ");
                    h = sc.nextInt();
                }
                switch (choice) {
                    case 1 -> System.out.println("Square area = " + squareArea(s));
                    case 2 -> System.out.println("Cube volume = " + cubeVolume(s));
                    case 3 -> System.out.println("Cube surface area = " + cubeSurfaceArea(s));
                    case 4 -> System.out.printf("Pyramid volume = %.2f%n", squarePyramidVolume(s, h));
                }
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        System.out.println("Program finished.");
    }
}