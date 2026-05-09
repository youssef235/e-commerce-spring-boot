package com.rodex.rodex.features.cart.data.mappers;

import org.springframework.stereotype.Component;

import com.rodex.rodex.features.auth.data.UserEntity;
import com.rodex.rodex.features.cart.data.entities.*;
import com.rodex.rodex.features.cart.domain.models.*;
import com.rodex.rodex.features.products.data.entities.ProductEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CartMapper {




    public Cart toDomain(CartEntity entity) {

        if (entity == null) return null;

        Cart cart = new Cart();
        cart.setId(entity.getId());
        cart.setUserId(entity.getUser().getId());
        cart.setTotalPrice(entity.getTotalPrice());


        cart.setItems(
                entity.getItems() == null
                        ? new ArrayList<>()
                        : entity.getItems()
                                .stream()
                                .map(item -> {
                                    CartItem ci = new CartItem();
                                    ci.setProductId(item.getProduct().getId());
                                    ci.setQuantity(item.getQuantity());
                                    ci.setPrice(item.getPrice());
                                    return ci;
                                })
                                .collect(Collectors.toCollection(ArrayList::new))
        );

        return cart;
    }




    public CartEntity toEntity(Cart cart) {

    if (cart == null) return null;

    CartEntity entity = new CartEntity();
    entity.setId(cart.getId());


    UserEntity user = new UserEntity();
    user.setId(cart.getUserId());
    entity.setUser(user);

    entity.setTotalPrice(cart.getTotalPrice());


    if (cart.getItems() != null) {

        List<CartItemEntity> items = cart.getItems().stream().map(i -> {

            CartItemEntity e = new CartItemEntity();

            ProductEntity product = new ProductEntity();
            product.setId(i.getProductId());

            e.setProduct(product);
            e.setQuantity(i.getQuantity());
            e.setPrice(i.getPrice());

            e.setCart(entity);

            return e;

        }).toList();

        entity.setItems(items);
    } else {
        entity.setItems(new ArrayList<>());
    }

    return entity;
}
}