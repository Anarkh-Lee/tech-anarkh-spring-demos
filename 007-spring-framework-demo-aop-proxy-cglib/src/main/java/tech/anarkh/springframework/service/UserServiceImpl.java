package tech.anarkh.springframework.service;

import java.util.Collections;
import java.util.List;

import tech.anarkh.springframework.entity.User;

/**
 * @author anarkh
 */
public class UserServiceImpl {

    /**
     * find user list.
     *
     * @return user list
     */
    public List<User> findUserList() {
        return Collections.singletonList(new User("anarkh", 18));
    }

    /**
     * add user
     */
    public void addUser() {
        // do something
    }

}
