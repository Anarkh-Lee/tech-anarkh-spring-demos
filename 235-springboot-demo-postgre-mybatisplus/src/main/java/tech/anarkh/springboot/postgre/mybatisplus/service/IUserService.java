package tech.anarkh.springboot.postgre.mybatisplus.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import tech.anarkh.springboot.postgre.mybatisplus.entity.User;
import tech.anarkh.springboot.postgre.mybatisplus.entity.query.UserQueryBean;

/**
 * @author anarkh
 */
public interface IUserService extends IService<User> {

    List<User> findList(UserQueryBean userQueryBean);

}
