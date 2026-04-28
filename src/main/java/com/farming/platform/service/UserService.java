package com.farming.platform.service;

import com.farming.platform.dto.UserDto;
import com.farming.platform.entity.Role;
import com.farming.platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserDto(user.getId(), user.getName(), user.getEmail(), user.getRole()))
                .toList();
    }

    public void deleteUser(Long userId, String adminEmail) {
        var admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        if (admin.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only admin can delete users");
        }

        if (admin.getId().equals(userId)) {
            throw new RuntimeException("Admin cannot delete own account");
        }

        userRepository.deleteById(userId);
    }
}
