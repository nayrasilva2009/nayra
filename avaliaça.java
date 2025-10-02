

import java.util.Scanner;

public class avaliaça {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("3.5: ");
        double primeiranota = scanner.nextDouble();

        System.out.println("8.8: ");
        double segundanota = scanner.nextDouble();

        double b1 = (primeiranota + segundanota) / 2;

        System.out.println("9.0: ");
        double terceiranota = scanner.nextDouble();

        System.out.println("10.0: ");
        double quartanota = scanner.nextDouble();

        double b2 =( terceiranota + quartanota)/2;
        System.out.println("9.7: ");
        double quintanota = scanner.nextDouble();

        System.out.println("9.1: ");
        double sextanota = scanner.nextDouble();

        double b3 =( quintanota + sextanota)/2;

        System.out.println("5.6: ");
        double setimanota = scanner.nextDouble();

        System.out.println("6.7: ");
        double oitavonota = scanner.nextDouble();

        double b4 =( setimanota + oitavonota)/2;






    }
}