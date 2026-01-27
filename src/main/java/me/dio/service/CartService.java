package me.dio.service;

import me.dio.domain.model.Cart;

public interface CartService {

    Cart findById(Long id);

    Cart create(Cart cartToCreate);
}
