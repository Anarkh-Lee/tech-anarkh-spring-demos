package tech.anarkh.springboot.mysql57.mybatisplus.xml.dao;

import org.apache.ibatis.annotations.Mapper;
import tech.anarkh.springboot.mysql57.mybatisplus.xml.entity.Role;
import tech.anarkh.springboot.mysql57.mybatisplus.xml.entity.query.RoleQueryBean;

import java.util.List;

/**
 * @author anarkh
 */
@Mapper
public interface IRoleDao {
    List<Role> findList(RoleQueryBean roleQueryBean);
}
