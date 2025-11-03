package com.itheima.mp.controller;


import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.itheima.mp.domain.dto.UserFormDTO;
import com.itheima.mp.domain.po.User;
import com.itheima.mp.domain.vo.UserVO;
import com.itheima.mp.service.IUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api(tags = "用户管理接口")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {


    private final IUserService userService;


    @ApiOperation("新增用户接口")
    @PostMapping
    public void saveUser(@RequestBody UserFormDTO userFormDTO){
        //1.把DTO拷贝到PO
        User user = new User();
        BeanUtils.copyProperties(userFormDTO, user);
        //2.新增
        userService.save(user);
    }

    //删除用户
    @ApiOperation("删除用户接口")
    @DeleteMapping("/{id}")
    public void deleteUserById(@ApiParam(value = "用户id") @PathVariable("id") Long id){
        //1.校验参数
        if(id == null){
            throw new IllegalArgumentException("用户id不能为空");
        }
        //2.删除
        userService.removeById(id);
    }

    //根据id查询用户
    @ApiOperation("根据id查询用户接口")
    @GetMapping("/{id}")
    public UserVO queryUserById(@ApiParam(value = "用户id") @PathVariable("id") Long id){
        //1.校验参数
        if(id == null){
            throw new IllegalArgumentException("用户id不能为空");
        }
        //2.查询
        User user = userService.getById(id);
        //3.拷贝到VO
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        //4.返回
        return userVO;
    }

    //批量查询用户
    @ApiOperation("批量查询用户接口")
    @GetMapping("/ids")
    public List<UserVO> queryUserByIds(@ApiParam(value = "用户id列表") @RequestParam("ids") List<Long> ids){
        //1.校验参数
        if(CollectionUtils.isEmpty(ids)){
            throw new IllegalArgumentException("用户id列表不能为空");
        }
        //2.查询
        List<User> users = userService.listByIds(ids);
        //3.拷贝到VO
        List<UserVO> userVOS = new ArrayList<>();
        for (User user : users) {
            UserVO userVO = new UserVO();
            BeanUtils.copyProperties(user, userVO);
            userVOS.add(userVO);
        }
        //4.返回
        return userVOS;
    }
}
