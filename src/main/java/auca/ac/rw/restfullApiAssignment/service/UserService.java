package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.User;
import auca.ac.rw.restfullApiAssignment.repository.UserRepository;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    public String addNewUser(User user) {
        Optional<User> existUser = userRepository.findById(user.getId());
        if(existUser.isPresent()) {
            return "User with id " + user.getId() + " already exists";
        }
        userRepository.save(user);
        return "User added successfully";
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> updateUser(Long id, User user) {
        Optional<User> existingUser = userRepository.findById(id);
        if(existingUser.isPresent()) {
            User updatedUser = existingUser.get();
            updatedUser.setUsername(user.getUsername());
            updatedUser.setEmail(user.getEmail());
            updatedUser.setPassword(user.getPassword());
            updatedUser.setFullName(user.getFullName());
            updatedUser.setAddress(user.getAddress());
            updatedUser.setPhone(user.getPhone());
            return Optional.of(userRepository.save(updatedUser));
        }
        return Optional.empty();
    }

    public boolean deleteUser(Long id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
