package tech.anarkh.springboot.shardingjdbc.jpa.tenant.dbhint.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.shardingjdbc.jpa.tenant.dbhint.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
