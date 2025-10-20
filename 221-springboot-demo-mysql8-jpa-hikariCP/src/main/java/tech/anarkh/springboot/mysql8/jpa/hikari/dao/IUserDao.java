package tech.anarkh.springboot.mysql8.jpa.hikari.dao;

import org.springframework.stereotype.Repository;
import tech.anarkh.springboot.mysql8.jpa.hikari.entity.User;

/**
 * @author anarkh
 */
@Repository
public interface IUserDao extends IBaseDao<User, Long> {

}
