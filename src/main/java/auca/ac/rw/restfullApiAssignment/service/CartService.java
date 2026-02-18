package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Cart;
import auca.ac.rw.restfullApiAssignment.repository.CartRepository;

@Service
public class CartService {
    
    @Autowired
    private CartRepository cartRepository;

    public String addNewCart(Cart cart) {
        Optional<Cart> existCart = cartRepository.findById(cart.getId());
        if(existCart.isPresent()) {
            return "Cart with id " + cart.getId() + " already exists";
        }
        cartRepository.save(cart);
        return "Cart added successfully";
    }

    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    public Optional<Cart> updateCart(Long id, Cart cart) {
        Optional<Cart> existingCart = cartRepository.findById(id);
        if(existingCart.isPresent()) {
            Cart updatedCart = existingCart.get();
            updatedCart.setUserId(cart.getUserId());
            updatedCart.setProductId(cart.getProductId());
            updatedCart.setQuantity(cart.getQuantity());
            updatedCart.setTotalPrice(cart.getTotalPrice());
            return Optional.of(cartRepository.save(updatedCart));
        }
        return Optional.empty();
    }

    public boolean deleteCart(Long id) {
        if(cartRepository.existsById(id)) {
            cartRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
