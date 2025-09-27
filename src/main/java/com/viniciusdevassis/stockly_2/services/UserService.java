package com.viniciusdevassis.stockly_2.services;

import com.viniciusdevassis.stockly_2.entities.User;
import com.viniciusdevassis.stockly_2.enums.Status;
import com.viniciusdevassis.stockly_2.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    @Transactional
    public User createUser(User user) {
        user.setStatus(Status.ACTIVE);
        user.setCreatedAt(LocalDateTime.now());
        repository.save(user);
        return user;
    }

    public List<User> findAllUsers() {
        return repository.findAll();
    }

    public User findUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public User updateUser(User obj, Long id) {
        User user = findUserById(id);

        user.setName(
                obj.getName() != null && !obj.getName().isBlank()
                ? obj.getName() : user.getName()
        );
        user.setEmail(
                obj.getEmail() != null && !obj.getEmail().isBlank()
                ? obj.getEmail() : user.getEmail()
        );

        user.setUpdatedAt(LocalDateTime.now());
        repository.save(user);
        return user;
    }

    @Transactional
    public void toggleUserStatus(Long id) {
        User user = findUserById(id);

        user.setStatus(user.getStatus() == Status.ACTIVE ? Status.INACTIVE : Status.ACTIVE);
        user.setUpdatedAt(LocalDateTime.now());
        repository.save(user);
    }
}
