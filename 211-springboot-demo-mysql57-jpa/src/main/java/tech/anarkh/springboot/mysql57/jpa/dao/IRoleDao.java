package tech.anarkh.springboot.mysql57.jpa.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.mysql57.jpa.entity.Role;

/**
 * @author anarkh
 */
@Repository
public interface IRoleDao extends IBaseDao<Role, Long> {

}
