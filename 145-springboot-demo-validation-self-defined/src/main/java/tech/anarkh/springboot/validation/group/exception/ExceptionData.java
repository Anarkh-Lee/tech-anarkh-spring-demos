package tech.anarkh.springboot.validation.group.exception;

import lombok.Builder;
import lombok.Data;
import lombok.Singular;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author anarkh
 */
@Data
@Builder
public class ExceptionData {

    @Singular
    private final List<Object> errors;

}
