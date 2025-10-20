package tech.anarkh.springboot.lombok.demo;

import lombok.Synchronized;

/**
 * @author anarkh
 */
public class SynchronizedExample {

    @Synchronized
    public static void hello() {
        System.out.println("world");
    }
}
