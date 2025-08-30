package com.jspiders.data.repo;

import com.jspiders.data.entities.OrderEntity;
import com.jspiders.data.util.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrdersRepository {
    public void createOrder(OrderEntity orderEntity){
        Session session = HibernateUtils.getSession();
        Transaction transaction = session.beginTransaction();
        session.persist(orderEntity);
        transaction.commit();
        session.close();
    }

    public OrderEntity findOrderById(long id){
        Session session = HibernateUtils.getSession();
        OrderEntity orderEntity = session.find(OrderEntity.class,id);
        return orderEntity;
    }

    public void updateOrder(OrderEntity orderEntity){
        Session session = HibernateUtils.getSession();
        Transaction transaction = session.beginTransaction();
        OrderEntity managedOrder = (OrderEntity) session.merge(orderEntity);
        transaction.commit();
        session.close();
    }

    public void disconnect(){
        HibernateUtils.shutdown();
    }
}
