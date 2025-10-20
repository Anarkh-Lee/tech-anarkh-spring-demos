package tech.anarkh.springboot.shardingjdbc.jpa.masterslave.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.shardingjdbc.jpa.masterslave.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
