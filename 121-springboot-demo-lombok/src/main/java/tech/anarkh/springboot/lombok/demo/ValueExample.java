package tech.anarkh.springboot.lombok.demo;

import lombok.NonNull;
import lombok.Value;

/**
 * @author anarkh
 */
@Value
public class ValueExample {
    @NonNull
    private int id;
    @NonNull
    private String shape;
    private int age;
}