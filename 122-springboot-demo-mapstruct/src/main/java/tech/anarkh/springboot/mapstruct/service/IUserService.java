package tech.anarkh.springboot.mapstruct.service;

import java.util.List;

import tech.anarkh.springboot.mapstruct.entity.param.UserQueryParam;
import tech.anarkh.springboot.mapstruct.entity.vo.UserVo;
import tech.anarkh.springboot.mapstruct.entity.vo.UserWithAddressVo;

/**
 * @author anarkh
 */
public interface IUserService {
    List<UserVo> userList(UserQueryParam userParam);

    UserWithAddressVo bindAddressTest(UserQueryParam userParam);
}
