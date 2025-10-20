package tech.anarkh.springframework.service;

import tech.anarkh.springframework.entity.User;

import java.util.List;

/**
 * @author anarkh
 */
public interface IUserService {

    /**
     * find user list.
     *
     * @return user list
     */
    List<User> findUserList();

    /**
     * add user
     */
    void addUser();
}
