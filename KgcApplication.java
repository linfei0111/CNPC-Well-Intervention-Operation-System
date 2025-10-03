package cn.kgc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@MapperScan(basePackages = "cn.kgc.mapper")
@SpringBootApplication
public class KgcApplication {
    public static void main(String[] args) {
        new SpringApplication().run(KgcApplication.class,args);
    }
}
