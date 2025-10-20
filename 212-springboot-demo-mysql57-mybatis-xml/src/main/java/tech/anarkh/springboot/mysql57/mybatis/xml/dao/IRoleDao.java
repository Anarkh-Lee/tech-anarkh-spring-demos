package tech.anarkh.springboot.mysql57.mybatis.xml.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import tech.anarkh.springboot.mysql57.mybatis.xml.entity.Role;
import tech.anarkh.springboot.mysql57.mybatis.xml.entity.query.RoleQueryBean;

/**
 * @author anarkh
 */
@Mapper
public interface IRoleDao {
    List<Role> findList(RoleQueryBean roleQueryBean);
}
