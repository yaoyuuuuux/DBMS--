package com.yaoyu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//告诉程序去哪个包找Mapper接口
//@MapperScan 就是批量扫描并实例化指定包下所有 @Mapper 接口，自动生成对应的代理对象（Bean），放到 Spring 容器里，这样 Service 层才能用 @Autowired 注入这些 Mapper。
@MapperScan("com.yaoyu.mapper")
public class DbmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(DbmsApplication.class, args);
    }

}
