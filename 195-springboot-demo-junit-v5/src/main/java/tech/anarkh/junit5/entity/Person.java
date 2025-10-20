package tech.anarkh.junit5.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Person
 *
 * @author anarkh
 */
@Data
@AllArgsConstructor
public class Person {

    private String firstName;

    private String lastName;
}
