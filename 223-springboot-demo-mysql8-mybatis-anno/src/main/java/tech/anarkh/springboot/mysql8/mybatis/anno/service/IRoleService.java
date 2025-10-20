package tech.anarkh.springboot.mysql8.mybatis.anno.service;


import tech.anarkh.springboot.mysql8.mybatis.anno.entity.Role;
import tech.anarkh.springboot.mysql8.mybatis.anno.entity.query.RoleQueryBean;

import java.util.List;

public interface IRoleService {

    List<Role> findList(RoleQueryBean roleQueryBean);

}
