package org.example.java_web_session14_bai5.service;

import org.example.java_web_session14_bai5.config.HibernateUtils;
import org.example.java_web_session14_bai5.model.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Map;

public class PaymentService {

    public void checkout(Long userId, Map<Long, Integer> cart) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            Wallet wallet = session.get(Wallet.class, userId);

            double total = 0;

            for (Map.Entry<Long, Integer> item : cart.entrySet()) {
                Product p = session.get(Product.class, item.getKey());

                if (p == null) throw new RuntimeException("Product not found");
                if (p.getStock() < item.getValue()) {
                    throw new RuntimeException("Out of stock: " + p.getName());
                }

                total += p.getPrice() * item.getValue();
            }

            if (wallet.getBalance() < total) {
                throw new RuntimeException("Insufficient balance");
            }

            for (Map.Entry<Long, Integer> item : cart.entrySet()) {

                Product p = session.get(Product.class, item.getKey());
                p.setStock(p.getStock() - item.getValue());

                session.update(p);
            }

            wallet.setBalance(wallet.getBalance() - total);
            session.update(wallet);

            Order order = new Order();
            order.setUserId(userId);
            order.setTotalAmount(total);
            order.setStatus("PAID");
            session.save(order);

            tx.commit();
            System.out.println("Payment success!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Payment failed: " + e.getMessage());
        } finally {
        session.close();
        }
    }

    public void deposit(Long userId, double amount) {
        Session session = HibernateUtils.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Wallet wallet = session.get(Wallet.class, userId);

        if (wallet == null) {
            wallet = new Wallet();
            wallet.setId(userId);
            wallet.setBalance(0);
        }

        wallet.setBalance(wallet.getBalance() + amount);
        session.saveOrUpdate(wallet);

        tx.commit();
        session.close();
    }
}