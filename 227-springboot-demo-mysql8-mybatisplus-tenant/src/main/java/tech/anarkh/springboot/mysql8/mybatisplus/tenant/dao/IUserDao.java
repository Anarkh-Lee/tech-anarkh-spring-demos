package tech.anarkh.springboot.mysql8.mybatisplus.tenant.dao;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import tech.anarkh.springboot.mysql8.mybatisplus.tenant.entity.User;
import tech.anarkh.springboot.mysql8.mybatisplus.tenant.entity.query.UserQueryBean;

/**
 * @author anarkh
 */
public interface IUserDao extends BaseMapper<User> {

    List<User> findList(UserQueryBean userQueryBean);
}
