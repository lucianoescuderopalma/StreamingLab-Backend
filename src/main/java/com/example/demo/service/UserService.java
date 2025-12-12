package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public User create(User u) {
        return repo.save(u);
    }

    public User update(Long id, User u) {
        User current = getById(id);
        if (current == null) return null;
        current.setName(u.getName());
        current.setEmail(u.getEmail());
        current.setPassword(u.getPassword());
        current.setRole(u.getRole());
        return repo.save(current);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
