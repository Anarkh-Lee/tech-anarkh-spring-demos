package tech.anarkh.springboot.helloworld.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.anarkh.springboot.helloworld.dao.UserRepository;
import tech.anarkh.springboot.helloworld.entity.User;
import tech.anarkh.springboot.helloworld.service.UserService;

/**
 * user service impl.
 *
 * @author anarkh
 */
@Service
public class UserServiceImpl implements UserService {

    /**
     * user dao.
     */
    @Autowired
    private UserRepository userDao;

    /**
     * @param user user
     */
    @Override
    public void addUser(User user) {
        userDao.save(user);
    }

    /**
     * @return user list
     */
    @Override
    public List<User> list() {
        return userDao.findAll();
    }

}
