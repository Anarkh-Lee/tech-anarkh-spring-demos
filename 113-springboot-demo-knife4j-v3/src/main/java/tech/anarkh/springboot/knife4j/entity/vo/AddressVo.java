package tech.anarkh.springboot.knife4j.entity.vo;

import lombok.Builder;
import lombok.Data;

/**
 * address.
 *
 * @author anarkh
 */
@Data
@Builder
public class AddressVo {

    private String city;

    private String zipcode;
}
