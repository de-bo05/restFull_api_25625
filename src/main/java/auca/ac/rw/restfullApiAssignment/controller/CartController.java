package auca.ac.rw.restfullApiAssignment.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Cart;
import auca.ac.rw.restfullApiAssignment.service.CartService;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> addNewCart(@RequestBody Cart cart) {
        String result = cartService.addNewCart(cart);
        if(result.equals("Cart added successfully")) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
        return new ResponseEntity<>(result, HttpStatus.CONFLICT);
    }

    @GetMapping
    public ResponseEntity<List<Cart>> getAllCarts() {
        List<Cart> carts = cartService.getAllCarts();
        return new ResponseEntity<>(carts, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCartById(@PathVariable Long id) {
        Optional<Cart> cart = cartService.getCartById(id);
        if(cart.isPresent()) {
            return new ResponseEntity<>(cart.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>("Cart not found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCart(@PathVariable Long id, @RequestBody Cart cart) {
        Optional<Cart> updatedCart = cartService.updateCart(id, cart);
        if(updatedCart.isPresent()) {
            return new ResponseEntity<>(updatedCart.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>("Cart not found", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCart(@PathVariable Long id) {
        if(cartService.deleteCart(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>("Cart not found", HttpStatus.NOT_FOUND);
    }
}
