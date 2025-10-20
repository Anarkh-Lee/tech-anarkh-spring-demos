package tech.anarkh.springboot.mysql8.mybatisplus.xml.dao;

import tech.anarkh.springboot.mysql8.mybatisplus.xml.entity.Role;
import tech.anarkh.springboot.mysql8.mybatisplus.xml.entity.query.RoleQueryBean;

import java.util.List;

/**
 * @author anarkh
 */
public interface IRoleDao {
    List<Role> findList(RoleQueryBean roleQueryBean);
}
