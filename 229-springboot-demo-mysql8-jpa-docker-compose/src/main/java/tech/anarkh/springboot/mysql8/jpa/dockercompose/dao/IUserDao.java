package tech.anarkh.springboot.mysql8.jpa.dockercompose.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.mysql8.jpa.dockercompose.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
