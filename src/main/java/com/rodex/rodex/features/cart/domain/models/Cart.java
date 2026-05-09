package com.rodex.rodex.features.cart.domain.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cart {

    private Long id;
    private Long userId;
    private List<CartItem> items = new ArrayList<>();
    private BigDecimal totalPrice = BigDecimal.ZERO;




    public void recalculateTotal() {

        if (items == null || items.isEmpty()) {
            this.totalPrice = BigDecimal.ZERO;
            return;
        }

        this.totalPrice = items.stream()
                .map(item -> item.getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }




    public void addItem(CartItem newItem) {

        if (newItem == null) return;

        if (items == null) {
            items = new ArrayList<>();
        }

        var existing = items.stream()
                .filter(i -> i.getProductId().equals(newItem.getProductId()))
                .findFirst();

        if (existing.isPresent()) {

            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + newItem.getQuantity());

        } else {
            items.add(newItem);
        }

        recalculateTotal();
    }




    public void removeItem(Long productId) {

        if (items == null || productId == null) return;

        items.removeIf(i -> i.getProductId().equals(productId));

        recalculateTotal();
    }




    public void updateItem(Long productId, int quantity) {

        if (items == null || productId == null) return;

        var item = items.stream()
                .filter(i -> i.getProductId().equals(productId))
                .findFirst()
                .orElse(null);

        if (item == null) return;

        if (quantity <= 0) {
            removeItem(productId);
        } else {
            item.setQuantity(quantity);
            recalculateTotal();
        }
    }





    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) {
        this.items = (items != null) ? items : new ArrayList<>();
    }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
}