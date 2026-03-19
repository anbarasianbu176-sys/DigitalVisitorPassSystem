package com.visitor.app;

import java.util.Scanner;

import com.visitor.dao.VisitorDAO;
import com.visitor.model.Visitor;

public class MainAPP {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VisitorDAO dao = new VisitorDAO();

        while (true) {

            System.out.println("\n--- Digital Visitor Pass System ---");
            System.out.println("1. Add Visitor");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter Visitor Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Purpose: ");
                    String purpose = sc.nextLine();

                    Visitor visitor = new Visitor(name, purpose);
                    dao.addVisitor(visitor);
                    break;

                case 2:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

}
