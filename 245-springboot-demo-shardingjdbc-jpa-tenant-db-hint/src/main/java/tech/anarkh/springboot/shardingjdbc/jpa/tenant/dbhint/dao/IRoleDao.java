package tech.anarkh.springboot.shardingjdbc.jpa.tenant.dbhint.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.shardingjdbc.jpa.tenant.dbhint.entity.Role;

/**
 * @author anarkh
 */
@Repository
public interface IRoleDao extends IBaseDao<Role, Long> {

}
