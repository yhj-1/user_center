//package com.yhj.user_center;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.ApplicationContext;
//
//@SpringBootTest
//class UserCenterApplicationTests {
//    @Autowired
//    ApplicationContext applicationContext;
//    @Test
//    void contextLoads() {
//        //通过名字来获取bean对象
//        DepController depController1 = (DepController) applicationContext.getBean("depController");
//        System.out.println(depController1);
//        for (int i = 0; i < 10; i++) {
//            DepController depController = (DepController) applicationContext.getBean("depController");
//            System.out.println(depController);
//        }
//        //通过类型来获取bean对象
//        DepController depController2 = applicationContext.getBean(DepController.class);
//        System.out.println(depController2);
//        //通过name来获取bean对象（带类型转换）：
//        DepController depController3 = applicationContext.getBean("depController", DepController.class);
//        System.out.println(depController3);
//    }
//
//}
