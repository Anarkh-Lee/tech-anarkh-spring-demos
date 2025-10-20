package tech.anarkh.springframework;

import tech.anarkh.springframework.proxy.UserLogProxy;
import tech.anarkh.springframework.service.UserServiceImpl;

/**
 * Cglib proxy demo.
 *
 * @author anarkh
 */
public class ProxyDemo {

    /**
     * main interface.
     *
     * @param args args
     */
    public static void main(String[] args) {
        // proxy
        UserServiceImpl userService = (UserServiceImpl) new UserLogProxy().getUserLogProxy(new UserServiceImpl());

        // call methods
        userService.findUserList();
        userService.addUser();
    }
}
