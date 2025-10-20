package tech.anarkh.springboot.mysql8.mybatis.xml.service;

import tech.anarkh.springboot.mysql8.mybatis.xml.entity.User;
import tech.anarkh.springboot.mysql8.mybatis.xml.entity.query.UserQueryBean;

import java.util.List;


/**
 * @author anarkh
 */
public interface IUserService {

    List<User> findList(UserQueryBean userQueryBean);

    User findById(Long id);

    int deleteById(Long id);

    int deleteByIds(Long[] ids);

    int update(User user);

    int save(User user);

    int updatePassword(User user);

}
