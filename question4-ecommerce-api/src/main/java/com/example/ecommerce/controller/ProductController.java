package main.java.com.example.ecommerce.controller;

import com.example.ecommerce.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public ProductController() {
        products.add(new Product(idCounter.getAndIncrement(), "Laptop", "Powerful laptop", 1200.0, "electronics", 10));
        products.add(new Product(idCounter.getAndIncrement(), "Headphones", "Noise-cancelling", 199.99, "electronics", 25));
        products.add(new Product(idCounter.getAndIncrement(), "Coffee Mug", "Ceramic mug", 9.99, "home", 100));
    }

    @GetMapping
    public ResponseEntity<List<Product>> list(@RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "10") int size,
                                              @RequestParam(required = false) String category,
                                              @RequestParam(required = false) String name,
                                              @RequestParam(required = false) Double minPrice,
                                              @RequestParam(required = false) Double maxPrice) {
        List<Product> result = products;
        if (category != null) result = result.stream().filter(p -> p.getCategory().equalsIgnoreCase(category)).collect(Collectors.toList());
        if (name != null) result = result.stream().filter(p -> p.getName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
        if (minPrice != null) result = result.stream().filter(p -> p.getPrice() >= minPrice).collect(Collectors.toList());
        if (maxPrice != null) result = result.stream().filter(p -> p.getPrice() <= maxPrice).collect(Collectors.toList());

        int fromIndex = page * size;
        if (fromIndex >= result.size()) return ResponseEntity.ok(new ArrayList<>());
        int toIndex = Math.min(fromIndex + size, result.size());
        return ResponseEntity.ok(result.subList(fromIndex, toIndex));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        Optional<Product> opt = products.stream().filter(p -> p.getId().equals(id)).findFirst();
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product p) {
        p.setId(idCounter.getAndIncrement());
        products.add(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> replace(@PathVariable Long id, @RequestBody Product p) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                p.setId(id);
                products.set(i, p);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Product> updateStock(@PathVariable Long id, @RequestParam int stock) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                p.setStock(stock);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = products.removeIf(p -> p.getId().equals(id));
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}

