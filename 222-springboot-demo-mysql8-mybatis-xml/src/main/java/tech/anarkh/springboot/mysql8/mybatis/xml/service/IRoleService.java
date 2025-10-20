package tech.anarkh.springboot.mysql8.mybatis.xml.service;

import tech.anarkh.springboot.mysql8.mybatis.xml.entity.Role;
import tech.anarkh.springboot.mysql8.mybatis.xml.entity.query.RoleQueryBean;

import java.util.List;

public interface IRoleService {

    List<Role> findList(RoleQueryBean roleQueryBean);

}
