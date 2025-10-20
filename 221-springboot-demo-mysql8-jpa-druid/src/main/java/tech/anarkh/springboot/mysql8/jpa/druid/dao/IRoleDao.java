package tech.anarkh.springboot.mysql8.jpa.druid.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.mysql8.jpa.druid.entity.Role;

/**
 * @author anarkh
 */
@Repository
public interface IRoleDao extends IBaseDao<Role, Long> {

}
