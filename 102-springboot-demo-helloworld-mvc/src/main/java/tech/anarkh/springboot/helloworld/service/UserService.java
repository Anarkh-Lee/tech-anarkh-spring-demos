package tech.anarkh.springboot.helloworld.service;

import java.util.List;

import tech.anarkh.springboot.helloworld.entity.User;

/**
 * user service.
 *
 * @author anarkh
 */
public interface UserService {

    /**
     * @param user user
     */
    void addUser(User user);

    /**
     * @return user list
     */
    List<User> list();

}
