package pe.edu.vallegrande.quality.repository;

import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.quality.model.User;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class UserRepository {

    private final List<User> users = new CopyOnWriteArrayList<>();

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public User save(User user) {
        users.add(user);
        return user;
    }

    public Optional<User> findById(String id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public boolean delete(String id) {
        return users.removeIf(user -> user.getId().equals(id));
    }
}
