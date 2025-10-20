package tech.anarkh.springboot.smartdoc.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.anarkh.springboot.smartdoc.entity.ResponseResult;
import tech.anarkh.springboot.smartdoc.entity.param.AddressParam;

/**
 * Address API.
 *
 * @author anarkh
 * @since 1.1
 */
@RestController
@RequestMapping("/address")
public class AddressController {
    /**
     * Add a new address.
     *
     * @param addressParam param
     * @return address
     */
    @PostMapping("add")
    public ResponseResult<String> add(AddressParam addressParam) {
        return ResponseResult.success("success");
    }

}
