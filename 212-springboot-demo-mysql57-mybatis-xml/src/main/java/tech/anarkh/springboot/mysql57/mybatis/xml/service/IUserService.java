package tech.anarkh.springboot.mysql57.mybatis.xml.service;

import java.util.List;

import tech.anarkh.springboot.mysql57.mybatis.xml.entity.User;
import tech.anarkh.springboot.mysql57.mybatis.xml.entity.query.UserQueryBean;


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
