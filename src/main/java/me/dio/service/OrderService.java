package me.dio.service;

import me.dio.domain.model.Order;
import java.util.List;

public interface OrderService {

    List<Order> findAll();

    Order findById(Long id);

    Order create(Order orderToCreate);

}
