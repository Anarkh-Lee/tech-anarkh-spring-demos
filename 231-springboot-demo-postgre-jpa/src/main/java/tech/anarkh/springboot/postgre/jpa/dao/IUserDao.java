package tech.anarkh.springboot.postgre.jpa.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.postgre.jpa.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
