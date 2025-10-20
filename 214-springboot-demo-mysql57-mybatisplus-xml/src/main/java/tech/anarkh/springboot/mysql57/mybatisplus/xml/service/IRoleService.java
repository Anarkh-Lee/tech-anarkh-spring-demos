package tech.anarkh.springboot.mysql57.mybatisplus.xml.service;

import tech.anarkh.springboot.mysql57.mybatisplus.xml.entity.Role;
import tech.anarkh.springboot.mysql57.mybatisplus.xml.entity.query.RoleQueryBean;

import java.util.List;

public interface IRoleService {

    List<Role> findList(RoleQueryBean roleQueryBean);

}
