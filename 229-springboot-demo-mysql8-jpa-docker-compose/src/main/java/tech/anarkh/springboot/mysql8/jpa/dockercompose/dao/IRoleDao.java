package tech.anarkh.springboot.mysql8.jpa.dockercompose.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.mysql8.jpa.dockercompose.entity.Role;

/**
 * @author anarkh
 */
@Repository
public interface IRoleDao extends IBaseDao<Role, Long> {

}
