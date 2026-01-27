package me.dio.service.impl;

import me.dio.domain.model.Cart;
import me.dio.domain.repository.CartRepository;
import me.dio.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    public CartServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Cart findById(Long id) {
        return cartRepository.findByIdWithGames(id)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));
    }

    @Override
    @Transactional
    public Cart create(Cart cartToCreate) {
        if (cartRepository.existsByUser(cartToCreate.getUser())) {
            throw new RuntimeException("Já existe um carrinho para este usuário");
        }
        return cartRepository.save(cartToCreate);
    }
}
