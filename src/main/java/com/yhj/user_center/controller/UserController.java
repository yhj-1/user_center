package com.yhj.user_center.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yhj.user_center.model.domain.User;
import com.yhj.user_center.model.domain.request.UserLoginRequest;
import com.yhj.user_center.model.domain.request.UserRegisterRequest;
import com.yhj.user_center.service.UserService;
import com.yhj.user_center.utils.Result;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.yhj.user_center.contant.UserConstant.ADMIN_ROLE;
import static com.yhj.user_center.contant.UserConstant.USER_LOGIN_STATE;

@RestController
@Slf4j
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;
    @PostMapping("/register")
    public Long userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        if (userRegisterRequest == null) {
            return null;
        }
        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();
        if (userAccount == null || userPassword == null || checkPassword == null) {
            return null;
        }
        return userService.userRegister(userAccount, userPassword, checkPassword);
    }
    @PostMapping("/login")
    public Result<User> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        if (userLoginRequest == null) {
            return null;
        }
        String userAccount = userLoginRequest.getUserAccount();
        String userPassword = userLoginRequest.getUserPassword();
        if (StringUtils.isAnyBlank(userAccount, userPassword)) {
            return null;
        }
        User user = userService.userLogin(userAccount, userPassword, request);
        if (user == null){
            return Result.error("user login failed");
        }else {
            return Result.success(user);
        }
    }

    @GetMapping("/search")
    public Result searchUser(String username, HttpServletRequest request) {
        if (!isAdmin(request)) {
            return Result.error("No permission");
        }
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotBlank(username)){
            userQueryWrapper.like("username", username);
        }
        List<User> userList = userService.list(userQueryWrapper);
        // 返回用户列表，脱敏处理密码的方法
        //1.
        List<User> list = userList.stream().peek(user -> userService.getSafetyUser(user)).toList();
        //2.
//        userList.forEach(user -> user.setUserPassword(null));
        return Result.success(list);
    }
    @PostMapping("/delete")
    public Result deleteUser(@RequestBody long id, HttpServletRequest request) {
        if (!isAdmin(request)) {
            return Result.error("No permission");
        }
        if (id <= 0) {
            return Result.error("Invalid parameter");
        }
        boolean b = userService.removeById(id);
        return b ? Result.success(null) : Result.error("Delete failed");
    }

    private boolean isAdmin(HttpServletRequest request) {
        // 仅管理员可查询
        Object userObj = request.getSession().getAttribute(USER_LOGIN_STATE);
        User user = (User) userObj;
        return user != null && user.getUseRole() == ADMIN_ROLE;
     }
}
