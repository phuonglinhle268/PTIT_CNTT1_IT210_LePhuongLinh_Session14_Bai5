package org.example.java_web_session14_bai5.ui;



import org.example.java_web_session14_bai5.service.PaymentService;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PaymentUI {

    private final PaymentService service = new PaymentService();

    public void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Deposit");
                System.out.println("2. Checkout");
                System.out.println("0. Exit");

                int choice = safeInt(sc);

                switch (choice) {
                    case 1 -> {
                        System.out.print("User ID: ");
                        Long uid = (long) safeInt(sc);
                        System.out.print("Amount: ");
                        double amount = safeInt(sc);
                        service.deposit(uid, amount);
                    }

                    case 2 -> {
                        System.out.print("User ID: ");
                        Long uid = (long) safeInt(sc);

                        Map<Long, Integer> cart = new HashMap<>();

                        System.out.print("Product ID: ");
                        Long pid = (long) safeInt(sc);
                        System.out.print("Quantity: ");
                        int qty = safeInt(sc);
                        cart.put(pid, qty);

                        service.checkout(uid, cart);
                    }

                    case 0 -> System.exit(0);
                }
        }
    }

    private int safeInt(Scanner sc) {
    while (true) {
        try {
            int val = Integer.parseInt(sc.nextLine());
            if (val < 0) throw new Exception();
            return val;
        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }
    }
}