package tech.anarkh.springframework.service;

import tech.anarkh.springframework.entity.User;

import java.util.Collections;
import java.util.List;

/**
 * @author anarkh
 */
public class UserServiceImpl implements IUserService {

    /**
     * find user list.
     *
     * @return user list
     */
    @Override
    public List<User> findUserList() {
        return Collections.singletonList(new User("anarkh", 18));
    }

    /**
     * add user
     */
    @Override
    public void addUser() {
        // do something
    }

}
