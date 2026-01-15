package com.mouritech.onlinefooddeliveryapplication.service;

import java.util.List;

//import javax.validation.Valid;

import org.springframework.http.ResponseEntity;

import com.mouritech.onlinefooddeliveryapplication.entity.Customer;
import com.mouritech.onlinefooddeliveryapplication.entity.OrderDetails;
import com.mouritech.onlinefooddeliveryapplication.entity.Restaurant;
import com.mouritech.onlinefooddeliveryapplication.exception.OrderNotFound;


public interface OrderService {


	public OrderDetails addOrder(OrderDetails order);
	public OrderDetails updateOrder(OrderDetails order);
	public OrderDetails removeOrder(OrderDetails order);
	public OrderDetails viewOrder(OrderDetails order);
    public List<OrderDetails> viewAllOrders(Restaurant res);
    public List<OrderDetails> viewAllOrders(Customer customer);

}
