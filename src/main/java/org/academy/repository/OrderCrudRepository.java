package org.academy.repository;

import java.util.List;
import java.util.UUID;

import org.academy.entity.Order;

public class OrderCrudRepository implements CrudRepository<Order, UUID> {

    @Override
    public boolean create(Order order) {
        return true;
    }

    @Override
    public Order getById(UUID orderId) {
        return null;
    }

    @Override
    public List<Order> getAll() {
        return List.of();
    }

    @Override
    public Order update(Order order) {
        return null;
    }

    @Override
    public Order delete(UUID orderId) {
        return null;
    }
}
