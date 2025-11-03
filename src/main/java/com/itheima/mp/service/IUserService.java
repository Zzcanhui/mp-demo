package com.itheima.mp.service;

import com.itheima.mp.domain.dto.UserFormDTO;
import com.itheima.mp.domain.po.User;

import java.util.List;

public interface IUserService {
    void saveUser(UserFormDTO userFormDTO);

    void save(User user);

    void removeById(Long id);

    User getById(Long id);

    List<User> listByIds(List<Long> ids);
}
