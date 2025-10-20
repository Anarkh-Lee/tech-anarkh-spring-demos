package tech.anarkh.springboot.mysql8.jpa.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.mysql8.jpa.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
