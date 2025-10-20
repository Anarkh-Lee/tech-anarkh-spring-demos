package tech.anarkh.springboot.validation.eh.entity.param;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * address.
 *
 * @author anarkh
 */
@Data
@Builder
@AllArgsConstructor
@ApiModel("Address")
public class AddressParam {
    
    private String city;

    private String zipcode;
}
