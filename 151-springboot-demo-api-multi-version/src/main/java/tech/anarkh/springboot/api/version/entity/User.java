package tech.anarkh.springboot.api.version.entity;

import lombok.Builder;
import lombok.Data;

/**
 * @author anarkh
 */
@Data
@Builder
public class User {
    /**
     * user's name.
     */
    private String name;

    /**
     * user's age.
     */
    private int age;
}
