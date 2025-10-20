package tech.anarkh.springboot2unit5.service;

import tech.anarkh.springboot2unit5.entity.User;

import java.util.List;

/**
 * user service
 */
public interface IUserService {

    /**
     * find all user.
     *
     * @return list
     */
    List<User> findAll();
}
