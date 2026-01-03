package com.wareops.app;

import java.util.Scanner;

public class WareOpsApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== WareOps Lite ====");
            System.out.println("1. Create Purchase Receipt");
            System.out.println("2. Create Sales Order");
            System.out.println("3. Dispatch Order");
            System.out.println("4. Monthly Sales Revenue (RPT-01)");
            System.out.println("5. Top Selling Products (RPT-02)");
            System.out.println("6. Low Stock Alert (RPT-03)");
            System.out.println("7. Supplier Spend (RPT-04)");
            System.out.println("8. Inbound vs Outbound Stock (RPT-05)");
            System.out.println("9. Late Deliveries (RPT-06)");
            System.out.println("10. Return Rate by Product (RPT-07)");
            System.out.println("11. Customer Revenue Ranking (RPT-08)");
            System.out.println("12. Customer Revenue (Names) (RPT-09)");
            System.out.println("13. Paged Order Listing (RPT-10)");
            System.out.println("14. Bulk Close Old Returns (RPT-11)");
            System.out.println("15. Bulk Delete Cancelled Orders (RPT-12)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Create Purchase Receipt - Not implemented yet");
                    break;

                case 2:
                    System.out.println("Create Sales Order - Not implemented yet");
                    break;

                case 3:
                    System.out.println("Dispatch Order - Not implemented yet");
                    break;

                case 4:
                    System.out.println("Monthly Sales Revenue Report");
                    break;

                case 5:
                    System.out.println("Top Selling Products Report");
                    break;

                case 6:
                    System.out.println("Low Stock Alert Report");
                    break;

                case 7:
                    System.out.println("Supplier Spend Report");
                    break;

                case 8:
                    System.out.println("Inbound vs Outbound Stock Report");
                    break;

                case 9:
                    System.out.println("Late Deliveries Report");
                    break;

                case 10:
                    System.out.println("Return Rate by Product Report");
                    break;

                case 11:
                    System.out.println("Customer Revenue Ranking Report");
                    break;

                case 12:
                    System.out.println("Customer Revenue (Names) Report");
                    break;

                case 13:
                    System.out.println("Paged Order Listing Report");
                    break;

                case 14:
                    System.out.println("Bulk Close Old Returns");
                    break;

                case 15:
                    System.out.println("Bulk Delete Cancelled Orders");
                    break;

                case 0:
                    System.out.println("Exiting WareOps Lite...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
