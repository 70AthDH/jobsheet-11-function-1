import java.util.Scanner;

public class CylinderConeAttendanceNo {
    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }

    static double cylinderSurfaceArea(double r, double h) {
        return 2 * Math.PI * r * (r + h);
    }

    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== CYLINDER & CONE ===");
            System.out.println("1. Circle area");
            System.out.println("2. Cylinder volume");
            System.out.println("3. Cylinder surface area");
            System.out.println("4. Cone volume");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Radius: ");
                double r = sc.nextDouble();
                double h = 0;
                if (choice != 1) {
                    System.out.print("Height: ");
                    h = sc.nextDouble();
                }
                switch (choice) {
                    case 1 -> System.out.printf("Circle area = %.2f%n", circleArea(r));
                    case 2 -> System.out.printf("Cylinder volume = %.2f%n", cylinderVolume(r, h));
                    case 3 -> System.out.printf("Cylinder surface area = %.2f%n", cylinderSurfaceArea(r, h));
                    case 4 -> System.out.printf("Cone volume = %.2f%n", coneVolume(r, h));
                }
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        System.out.println("Program finished.");
    }
}