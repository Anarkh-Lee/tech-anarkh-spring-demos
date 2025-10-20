package tech.anarkh.springframework.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.anarkh.springframework.entity.User;

/**
 * @author anarkh
 */
@Configuration
public class BeansConfig {

    @Bean(name = "user", initMethod = "doInit", destroyMethod = "doDestroy")
    public User create() {
        User user = new User();
        user.setName("anarkh");
        user.setAge(18);
        return user;
    }
}
