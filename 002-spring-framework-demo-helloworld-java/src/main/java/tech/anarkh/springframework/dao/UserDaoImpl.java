package tech.anarkh.springframework.dao;
import tech.anarkh.springframework.entity.User;

import java.util.Collections;
import java.util.List;

/**
 * @author anarkh
 */
public class UserDaoImpl {

    /**
     * init.
     */
    public UserDaoImpl() {
    }

    /**
     * mocked to find user list.
     *
     * @return user list
     */
    public List<User> findUserList() {
        return Collections.singletonList(new User("anarkh", 18));
    }
}
