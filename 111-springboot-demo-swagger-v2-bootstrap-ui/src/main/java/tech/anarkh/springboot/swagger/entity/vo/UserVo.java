package tech.anarkh.springboot.swagger.entity.vo;

import lombok.Builder;
import lombok.Data;

/**
 * user.
 *
 * @author anarkh
 */
@Data
@Builder
public class UserVo {

    private String name;

    private int age;

    private AddressVo address;
}
