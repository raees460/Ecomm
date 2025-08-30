package com.jspiders.services;

import com.jspiders.data.entities.OrderEntity;
import com.jspiders.data.entities.OrderItemsEntity;
import com.jspiders.data.entities.ShippingAddressEntity;
import com.jspiders.data.repo.OrdersRepository;

import java.util.List;

public class OrderService {

    private final OrdersRepository ordersRepository = new OrdersRepository();
    public void createOrder(){
        ShippingAddressEntity shippingAddressEntity = new ShippingAddressEntity();
        shippingAddressEntity.setArea("hebbal");
        shippingAddressEntity.setCity("bangalore");
        shippingAddressEntity.setPinCode(50001);
        shippingAddressEntity.setType("Office");

        //for orderitem table
        OrderItemsEntity orderItem1 = new OrderItemsEntity();
        orderItem1.setName("item1");
        orderItem1.setPrice(30000);
        orderItem1.setQty(3);

        OrderItemsEntity orderItem2 = new OrderItemsEntity();
        orderItem1.setName("item2");
        orderItem1.setPrice(40000);
        orderItem1.setQty(2);

        OrderEntity ordersEntity = new OrderEntity();

        //set orderItems to orderEntity
        ordersEntity.addOrderItem(orderItem1);//<----set orderitem1 to orderEntity
        ordersEntity.addOrderItem(orderItem2);//<----set orderitem2 to orderEntity

        List<OrderItemsEntity> orderItems = ordersEntity.getOrderItems();
        double totalPrice = 0;
        for(int i=0;i<orderItems.size();i++){
            totalPrice = totalPrice + orderItems.get(i).getPrice();
        }
        ordersEntity.setPrice(totalPrice);
        int totalQty = ordersEntity.getOrderItems().size();
        ordersEntity.setQty(totalQty);


        ordersEntity.setShippingAddress(shippingAddressEntity);
        shippingAddressEntity.setOrders(ordersEntity);

        ordersRepository.createOrder(ordersEntity);
    }

    public void findOrderById(long id){
        OrderEntity ordersEntity =  ordersRepository.findOrderById(id);
        System.out.println(ordersEntity);
    }

    public void updateOrder(long id){
        OrderEntity orderEntity = ordersRepository.findOrderById(id);

        orderEntity.setPrice(30000);
        orderEntity.setQty(5);

        ShippingAddressEntity shippingAddressEntity = new ShippingAddressEntity();
        shippingAddressEntity.setArea("nagawara");
        shippingAddressEntity.setCity("bangalore");
        shippingAddressEntity.setPinCode(50002);
        shippingAddressEntity.setType("Office1");

        orderEntity.setShippingAddress(shippingAddressEntity);
        shippingAddressEntity.setOrders(orderEntity);

        ordersRepository.updateOrder(orderEntity);

    }
    public void deleteById(long id){
        OrderEntity orderEntity = ordersRepository.findOrderById(id);

    }

    public void disconnect(){
        ordersRepository.disconnect();
    }

}
