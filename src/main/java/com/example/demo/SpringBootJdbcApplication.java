package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.Beans.DbBeans;

@SpringBootApplication
public class SpringBootJdbcApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringBootJdbcApplication.class, args);
		DbBeans bean = container.getBean(DbBeans.class);
//		bean.addRecord();
		bean.getAllDetails();

	}

}
