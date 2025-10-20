package tech.anarkh.springboot.mysql8.mybatisplus.tenant.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import tech.anarkh.springboot.mysql8.mybatisplus.tenant.entity.User;
import tech.anarkh.springboot.mysql8.mybatisplus.tenant.entity.query.UserQueryBean;

/**
 * @author anarkh
 */
public interface IUserService extends IService<User> {

    List<User> findList(UserQueryBean userQueryBean);

}
