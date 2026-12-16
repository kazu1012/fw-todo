package com.example.todoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication … 「ここがアプリのスタート地点」という付箋
//   この付箋があると、同じフォルダ以下の @Controller や @Mapper を
//   Springが自動で探して準備してくれる
@SpringBootApplication
public class TodoappApplication {

	public static void main(String[] args) {
		SpringApplication.run(TodoappApplication.class, args);
	}

}
