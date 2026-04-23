package com.ex.ss14bai3.service;

import com.ex.ss14bai3.HibernateUtils;
import com.ex.ss14bai3.model.entity.Order;
import com.ex.ss14bai3.model.entity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderService {

    public void buyProduct(Long productId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Product product = session.find(Product.class, productId);
            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }
            if (product.getStock() <= 0) {
                throw new RuntimeException("Hết hàng");
            }
            product.setStock(product.getStock() - 1);
            Order order = new Order();
            order.setProductId(productId);
            order.setStatus("SUCCESS");
            session.persist(order);
            tx.commit();

            System.out.println("Mua thành công!");

        } catch (org.hibernate.StaleObjectStateException | jakarta.persistence.OptimisticLockException e) {

            System.out.println("Hệ thống đang bận, vui lòng thử lại");

            if (tx != null) tx.rollback();

        } catch (Exception e) {

            System.out.println("Lỗi: " + e.getMessage());

            if (tx != null) tx.rollback();

        } finally {
            session.close();
        }
    }
}

