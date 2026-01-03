package com.wareops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.wareops.entity.Warehouse;
import com.wareops.util.HibernateUtil;

public class WarehouseDao {

    public void saveWarehouse(Warehouse w) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(w);

        tx.commit();
        session.close();

        System.out.println("Warehouse Saved Successfully");
    }
}
