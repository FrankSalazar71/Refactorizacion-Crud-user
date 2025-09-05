package pe.edu.vallegrande.quality.service;

import org.springframework.stereotype.Service;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;

import java.util.*;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> getAll() {
        List<User> data = new ArrayList<>(repo.getUsers());
        data.sort(Comparator.comparing(User::getName, Comparator.nullsFirst(String::compareToIgnoreCase)));
        return data;
    }

    public User create(User user) {
        validateUser(user);
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }
        return repo.save(user);
    }

    public Optional<User> find(String id) {
        return repo.findById(id);
    }

    public boolean remove(String id) {
        return repo.delete(id);
    }

    private void validateUser(User user) {
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (user.getAge() == null) {
            user.setAge(0);
        }
    }
}
