package tech.anarkh.springframework;

import tech.anarkh.springframework.proxy.UserLogProxy;
import tech.anarkh.springframework.service.IUserService;
import tech.anarkh.springframework.service.UserServiceImpl;

/**
 * Jdk proxy demo.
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
        // generate proxy file, under 'com/sun/proxy'
        System.setProperty("sun.misc.ProxyGenerator.saveGeneratedFiles", "true");

        // proxy
        IUserService userService = new UserLogProxy(new UserServiceImpl()).getLoggingProxy();

        // call methods
        userService.findUserList();
        userService.addUser();
    }
}
