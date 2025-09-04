package lk.jiat.ee.ejb.bean;

import jakarta.ejb.Stateless;
import lk.jiat.ee.core.model.User;
import lk.jiat.ee.ejb.remote.UserService;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class UserSessionBean implements UserService, Serializable {

    private static final List<User> users = new ArrayList<>();

    // Initialize with some test data
    static {
       users.add(new User(1,"Nuhan Gunarathna","nuhan@gmail.com","123"));
        users.add(new User(2,"Tarin Gunarathna","taringunarathna25@gmail.com","456"));
    }

    @Override
    public User getUserById(int id) {
        return users.stream()
                .filter(u -> u.getUserId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(users); // Return a copy of the list
    }

    @Override
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void updateUser(User user) {

    }

    @Override
    public void deleteUser(User user) {

    }
}
