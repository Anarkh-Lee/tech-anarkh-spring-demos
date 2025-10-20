package tech.anarkh.springboot.postgre.jpa.druid.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.postgre.jpa.druid.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
