package tech.anarkh.springboot.shardingjdbc.jpa.tenant.db.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.shardingjdbc.jpa.tenant.db.entity.Role;

/**
 * @author anarkh
 */
@Repository
public interface IRoleDao extends IBaseDao<Role, Long> {

}
