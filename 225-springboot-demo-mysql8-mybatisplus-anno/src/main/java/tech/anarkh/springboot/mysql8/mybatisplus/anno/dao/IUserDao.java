package tech.anarkh.springboot.mysql8.mybatisplus.anno.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import tech.anarkh.springboot.mysql8.mybatisplus.anno.entity.User;
import tech.anarkh.springboot.mysql8.mybatisplus.anno.entity.query.UserQueryBean;

import java.util.List;

/**
 * @author anarkh
 */
public interface IUserDao extends BaseMapper<User> {

    List<User> findList(UserQueryBean userQueryBean);
}
