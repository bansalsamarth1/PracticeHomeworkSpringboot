package com.example.homework;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HomeworkAssgnementApplication implements CommandLineRunner {
private final CakeBaker cakebaker ;
public HomeworkAssgnementApplication(CakeBaker cakebaker){
	this.cakebaker=cakebaker;
}
	public static void main(String[] args)
	{
		SpringApplication.run(HomeworkAssgnementApplication.class, args);
	}



	@Override
	public void run(String... args) throws Exception {
		cakebaker.bakeCake();
	}
}
