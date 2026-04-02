package com.codesnippet.scheduledemo.schedulers;


import com.codesnippet.scheduledemo.entity.Order;
import com.codesnippet.scheduledemo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

/*
it is normal order scheduler which runs job for every 1 sec and after app up it will delay for 10 sec
 to run the job.
 */
@Service
public class OrderScheduler {

    @Autowired
    private OrderRepository orderRepository;

    //@Scheduled(initialDelay = 10000, fixedRate = 1000) used for normal scheduling
    public void processPendingOrders() {
        System.out.println("Processing Orders");
        List<Order> orders = orderRepository.findByStatus("PENDING");
        orders.forEach(order -> {
            order.setStatus("COMPLETED");
            System.out.println(order.getCustomerEmail());
            orderRepository.save(order);
        });
        System.out.println("Processed pending orders"+ orders.size());
    }
}
