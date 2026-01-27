package me.dio.controller;

import me.dio.domain.model.Cart;
import me.dio.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Buscar carrinho por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cart> findById(@PathVariable Long id) {
        return ResponseEntity.ok(cartService.findById(id));
    }

    // Criar novo carrinho
    @PostMapping
    public ResponseEntity<Cart> create(@RequestBody Cart cartToCreate) {
        Cart cartCreated = cartService.create(cartToCreate);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(cartCreated.getId())
                .toUri();
        return ResponseEntity.created(location).body(cartCreated);
    }
}
