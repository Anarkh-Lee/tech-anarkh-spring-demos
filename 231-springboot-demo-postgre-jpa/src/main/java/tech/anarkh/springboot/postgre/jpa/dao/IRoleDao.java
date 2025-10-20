package tech.anarkh.springboot.postgre.jpa.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.postgre.jpa.entity.Role;

/**
 * @author anarkh
 */
@Repository
public interface IRoleDao extends IBaseDao<Role, Long> {

}
