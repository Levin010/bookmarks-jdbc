package com.levdev.bookmarks_jdbc;

import org.springframework.boot.SpringApplication;

public class TestBookmarksJdbcApplication {

	public static void main(String[] args) {
		SpringApplication.from(BookmarksJdbcApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
