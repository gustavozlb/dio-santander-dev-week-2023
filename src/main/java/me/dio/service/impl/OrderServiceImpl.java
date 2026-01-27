package me.dio.service.impl;

import me.dio.domain.model.Order;
import me.dio.domain.repository.OrderRepository;
import me.dio.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAllWithGames();
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findByIdWithGames(id)
                .orElseThrow(() -> new RuntimeException("Order não encontrada"));
    }

    @Override
    public Order create(Order orderToCreate) {
        boolean exists = orderRepository.findAllWithGames().stream()
                .anyMatch(order -> order.getUser().equals(orderToCreate.getUser())
                        && order.getGames().equals(orderToCreate.getGames()));

        if (exists) {
            throw new RuntimeException("Já existe pedido para este usuário com os mesmos jogos");
        }

        return orderRepository.save(orderToCreate);
    }
}
