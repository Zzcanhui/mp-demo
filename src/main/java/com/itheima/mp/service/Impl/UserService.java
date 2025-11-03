package com.itheima.mp.service.Impl;

import com.itheima.mp.domain.dto.UserFormDTO;
import com.itheima.mp.domain.po.User;
import com.itheima.mp.mapper.UserMapper;
import com.itheima.mp.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.itheima.mp.domain.po.User;
import com.itheima.mp.mapper.UserMapper;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final UserMapper userMapper;

    @Override
    public void saveUser(UserFormDTO userFormDTO) {
        // 1. 校验参数
        if (userFormDTO == null) {
            throw new IllegalArgumentException("用户表单参数不能为空");
        }
        // 2. 转换为实体对象
        User user = new User();
        BeanUtils.copyProperties(userFormDTO, user);
        // 3. 保存到数据库
        userMapper.insert(user);
    }

    @Override
    public void save(User user) {
        userMapper.insert(user);
    }

    @Override
    public void removeById(Long id) {
        userMapper.deleteById(id);
    }

    @Override
    public User getById(Long id) {
        return userMapper.selectById(id);
    }

    @Override
    public List<User> listByIds(List<Long> ids) {
        return userMapper.selectBatchIds(ids);
    }
}
