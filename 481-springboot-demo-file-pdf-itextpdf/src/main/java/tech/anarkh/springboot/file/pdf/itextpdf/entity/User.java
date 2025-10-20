package tech.anarkh.springboot.file.pdf.itextpdf.entity;

import lombok.Builder;
import lombok.Data;

/**
 * @author anarkh
 */
@Builder
@Data
public class User implements BaseEntity {

    /**
     * user id.
     */
    private Long id;

    /**
     * username.
     */
    private String userName;

    /**
     * email.
     */
    private String email;

    /**
     * phoneNumber.
     */
    private long phoneNumber;

    /**
     * description.
     */
    private String description;


}
