package tech.anarkh.springboot.postgre.mybatisplus.controller;


import java.util.List;

import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.anarkh.springboot.postgre.mybatisplus.entity.Role;
import tech.anarkh.springboot.postgre.mybatisplus.entity.query.RoleQueryBean;
import tech.anarkh.springboot.postgre.mybatisplus.entity.response.ResponseResult;
import tech.anarkh.springboot.postgre.mybatisplus.service.IRoleService;

/**
 * @author anarkh
 */
@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private IRoleService roleService;

    /**
     * @return role list
     */
    @ApiOperation("Query Role List")
    @GetMapping("list")
    public ResponseResult<List<Role>> list(RoleQueryBean roleQueryBean) {
        return ResponseResult.success(roleService.findList(roleQueryBean));
    }
}
