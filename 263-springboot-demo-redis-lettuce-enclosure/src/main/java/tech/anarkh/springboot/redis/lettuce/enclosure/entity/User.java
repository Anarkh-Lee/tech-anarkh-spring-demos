package tech.anarkh.springboot.redis.lettuce.enclosure.entity;

import lombok.Getter;
import lombok.Setter;

/**
 * @author anarkh
 */
@Getter
@Setter
public class User {

    /**
     * user id.
     */
    private Long id;

    /**
     * username.
     */
    private String userName;

}
