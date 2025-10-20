package tech.anarkh.springboot.mysql57.druid.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.mysql57.druid.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
