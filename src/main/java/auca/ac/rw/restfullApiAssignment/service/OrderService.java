package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Order;
import auca.ac.rw.restfullApiAssignment.repository.OrderRepository;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;

    public String addNewOrder(Order order) {
        Optional<Order> existOrder = orderRepository.findById(order.getId());
        if(existOrder.isPresent()) {
            return "Order with id " + order.getId() + " already exists";
        }
        orderRepository.save(order);
        return "Order added successfully";
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public Optional<Order> updateOrder(Long id, Order order) {
        Optional<Order> existingOrder = orderRepository.findById(id);
        if(existingOrder.isPresent()) {
            Order updatedOrder = existingOrder.get();
            updatedOrder.setUserId(order.getUserId());
            updatedOrder.setTotalAmount(order.getTotalAmount());
            updatedOrder.setStatus(order.getStatus());
            updatedOrder.setOrderDate(order.getOrderDate());
            updatedOrder.setShippingAddress(order.getShippingAddress());
            return Optional.of(orderRepository.save(updatedOrder));
        }
        return Optional.empty();
    }

    public boolean deleteOrder(Long id) {
        if(orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
