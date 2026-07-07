import java.util.Scanner;

public class ElectricityBillCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Electricity Bill Calculator =====");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 100) {
            bill = units * 1.50;
        } else if (units <= 200) {
            bill = (100 * 1.50) + ((units - 100) * 2.50);
        } else if (units <= 300) {
            bill = (100 * 1.50) + (100 * 2.50) + ((units - 200) * 4.00);
        } else {
            bill = (100 * 1.50) + (100 * 2.50) + (100 * 4.00) + ((units - 300) * 6.00);
        }

        double surcharge = 0;

        if (bill > 1000) {
            surcharge = bill * 0.05;
        }

        double totalBill = bill + surcharge;

        System.out.println("\n========== Electricity Bill ==========");
        System.out.println("Customer Name : " + name);
        System.out.println("Units Used    : " + units);
        System.out.printf("Bill Amount   : ₹%.2f%n", bill);
        System.out.printf("Surcharge     : ₹%.2f%n", surcharge);
        System.out.println("--------------------------------------");
        System.out.printf("Total Amount  : ₹%.2f%n", totalBill);
        System.out.println("======================================");

        sc.close();
    }
}