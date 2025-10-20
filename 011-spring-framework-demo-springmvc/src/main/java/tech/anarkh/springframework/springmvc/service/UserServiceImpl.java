package tech.anarkh.springframework.springmvc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.anarkh.springframework.springmvc.dao.UserDaoImpl;
import tech.anarkh.springframework.springmvc.entity.User;

import java.util.List;

/**
 * @author anarkh
 */
@Service
public class UserServiceImpl {

    /**
     * user dao impl.
     */
    @Autowired
    private UserDaoImpl userDao;

    /**
     * find user list.
     *
     * @return user list
     */
    public List<User> findUserList() {
        return userDao.findUserList();
    }

}
