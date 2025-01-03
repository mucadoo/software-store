package persistence;

import entities.User;

public interface UserDaoInterface {
    public User login(String username, String password);
}
