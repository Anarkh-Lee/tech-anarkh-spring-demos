package tech.anarkh.springboot.mapstruct.entity.param;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author anarkh
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserQueryParam {
    private Long id;
    private String username;
}
