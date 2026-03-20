package com.yhj.user_center.service;
import java.util.Date;


import com.yhj.user_center.model.domain.User;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class UserServiceTest {

    @Resource
    private UserService userService;
    @Test
    public void testAddUser() {
        User user = new User();
        user.setUsername("youhuajie");
        user.setUserAccount("134");//账号
        user.setAvatarUrl("https://img-s.msn.cn/tenant/amp/entityid/AA1XwHOu.img?w=768&h=432&m=6");
        user.setGender(0);
        user.setUserPassword("123456");
        user.setPhone("1234567891");
        user.setEmail("123@qq.com");
        user.setUserStatus(0);//0-正常，1-禁用
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        user.setIsDelete(0);
        boolean save = userService.save(user);
        System.out.println(user.getId());
        assertTrue(save);
    }
    @Test
    public void testUpdateUser() {
        String userAccount = "youhuaj";
        String userPassword = "";
        String checkPassword = "123456";
        long reslut = userService.userRegister(userAccount, userPassword, checkPassword);
        Assertions.assertEquals(-1, reslut);
        //校验账户小于4
        userAccount = "yhj";
        reslut = userService.userRegister( userAccount, userPassword, checkPassword);
        Assertions.assertEquals(-1, reslut);
        //校验密码小于8
        userAccount = "youhuaj";
        userPassword = "1234567";
        reslut = userService.userRegister( userAccount, userPassword, checkPassword);
        Assertions.assertEquals(-1, reslut);
        //校验特殊字符
        userAccount = "yo—— ajie";
        userPassword = "12345678";
        reslut = userService.userRegister( userAccount, userPassword, checkPassword);        Assertions.assertEquals(-1, reslut);
        //校验密码和校验密码相同
        userAccount = "youhuaj";
        checkPassword = "123456789";
        reslut = userService.userRegister( userAccount, userPassword, checkPassword);
        Assertions.assertEquals(-1, reslut);
        //账户不能重复
        userAccount = "youhuajie";
        userPassword = "123456789";
        reslut = userService.userRegister( userAccount, userPassword, checkPassword);
        Assertions.assertEquals(-1, reslut);
        userAccount = "youhuaj";
        reslut = userService.userRegister( userAccount, userPassword, checkPassword);
        Assertions.assertEquals(-1, reslut);
        log.info("用户注册成功，用户id:{}", reslut);
    }

}