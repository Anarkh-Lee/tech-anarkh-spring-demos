package tech.anarkh.springboot.postgre.jpa.druid.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.postgre.jpa.druid.entity.Role;

/**
 * @author anarkh
 */
@Repository
public interface IRoleDao extends IBaseDao<Role, Long> {

}
