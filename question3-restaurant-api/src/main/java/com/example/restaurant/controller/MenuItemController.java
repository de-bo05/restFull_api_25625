package main.java.com.example.restaurant.controller;

import main.java.com.example.restaurant.model.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/menu")
public class MenuItemController {
    private final List<MenuItem> menu = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public MenuItemController() {
        menu.add(new MenuItem(idCounter.getAndIncrement(), "Margherita Pizza", "Classic cheese pizza", 8.99, true));
        menu.add(new MenuItem(idCounter.getAndIncrement(), "Caesar Salad", "Romaine, croutons, dressing", 6.50, true));
        menu.add(new MenuItem(idCounter.getAndIncrement(), "Seasonal Soup", "Chef's choice", 4.50, false));
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> list(@RequestParam(required = false) String name,
                                               @RequestParam(required = false) Boolean available,
                                               @RequestParam(required = false) Double minPrice,
                                               @RequestParam(required = false) Double maxPrice) {
        List<MenuItem> result = menu;
        if (name != null) result = result.stream().filter(m -> m.getName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
        if (available != null) result = result.stream().filter(m -> m.isAvailable() == available).collect(Collectors.toList());
        if (minPrice != null) result = result.stream().filter(m -> m.getPrice() >= minPrice).collect(Collectors.toList());
        if (maxPrice != null) result = result.stream().filter(m -> m.getPrice() <= maxPrice).collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> get(@PathVariable Long id) {
        Optional<MenuItem> opt = menu.stream().filter(m -> m.getId().equals(id)).findFirst();
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem m) {
        m.setId(idCounter.getAndIncrement());
        menu.add(m);
        return ResponseEntity.status(HttpStatus.CREATED).body(m);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> replace(@PathVariable Long id, @RequestBody MenuItem m) {
        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).getId().equals(id)) {
                m.setId(id);
                menu.set(i, m);
                return ResponseEntity.ok(m);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MenuItem> patchAvailability(@PathVariable Long id, @RequestParam boolean available) {
        for (MenuItem m : menu) {
            if (m.getId().equals(id)) {
                m.setAvailable(available);
                return ResponseEntity.ok(m);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = menu.removeIf(m -> m.getId().equals(id));
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
