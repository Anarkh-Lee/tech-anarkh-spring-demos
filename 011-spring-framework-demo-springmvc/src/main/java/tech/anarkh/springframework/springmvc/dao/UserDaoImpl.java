package tech.anarkh.springframework.springmvc.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springframework.springmvc.entity.User;

import java.util.Collections;
import java.util.List;

/**
 * @author anarkh
 */
@Repository
public class UserDaoImpl {

    /**
     * mocked to find user list.
     *
     * @return user list
     */
    public List<User> findUserList() {
        return Collections.singletonList(new User("anarkh", 18));
    }
}
