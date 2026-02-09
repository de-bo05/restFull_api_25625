package com.example.userprofile.controller;

import com.example.userprofile.dto.ApiResponse;
import com.example.userprofile.model.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserProfileController {
    private final List<UserProfile> users = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public UserProfileController() {
        users.add(new UserProfile(idCounter.getAndIncrement(), "alice", "alice@example.com", "Alice Johnson", "Developer"));
        users.add(new UserProfile(idCounter.getAndIncrement(), "bob", "bob@example.com", "Bob Smith", "Designer"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> list(@RequestParam(required = false) String username,
                                                               @RequestParam(required = false) String email) {
        List<UserProfile> result = users;
        if (username != null) result = result.stream().filter(u -> u.getUsername().toLowerCase().contains(username.toLowerCase())).collect(Collectors.toList());
        if (email != null) result = result.stream().filter(u -> u.getEmail().toLowerCase().contains(email.toLowerCase())).collect(Collectors.toList());
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfile>> get(@PathVariable Long id) {
        Optional<UserProfile> opt = users.stream().filter(u -> u.getId().equals(id)).findFirst();
        if (opt.isPresent()) return ResponseEntity.ok(new ApiResponse<>(200, "OK", opt.get()));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(404, "Not Found", null));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> create(@RequestBody UserProfile u) {
        u.setId(idCounter.getAndIncrement());
        users.add(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(201, "Created", u));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfile>> replace(@PathVariable Long id, @RequestBody UserProfile u) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                u.setId(id);
                users.set(i, u);
                return ResponseEntity.ok(new ApiResponse<>(200, "OK", u));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(404, "Not Found", null));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfile>> patchBio(@PathVariable Long id, @RequestParam String bio) {
        for (UserProfile u : users) {
            if (u.getId().equals(id)) {
                u.setBio(bio);
                return ResponseEntity.ok(new ApiResponse<>(200, "OK", u));
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(404, "Not Found", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        boolean removed = users.removeIf(u -> u.getId().equals(id));
        if (removed) return ResponseEntity.ok(new ApiResponse<>(200, "Deleted", null));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(404, "Not Found", null));
    }
}
