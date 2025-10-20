package tech.anarkh.springboot.postgre.mybatisplus.dao;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import tech.anarkh.springboot.postgre.mybatisplus.entity.User;
import tech.anarkh.springboot.postgre.mybatisplus.entity.query.UserQueryBean;

/**
 * @author anarkh
 */
public interface IUserDao extends BaseMapper<User> {

    List<User> findList(UserQueryBean userQueryBean);
}
