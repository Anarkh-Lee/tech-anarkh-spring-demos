package tech.anarkh.springboot.smartdoc.entity.vo;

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
    /**
     * city.
     */
    private String city;

    /**
     * zip code.
     */
    private String zipcode;
}
