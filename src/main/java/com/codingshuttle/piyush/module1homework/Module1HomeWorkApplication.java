package com.codingshuttle.piyush.module1homework;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1HomeWorkApplication implements CommandLineRunner {

    private final CakeBaker cakeBaker;

    Module1HomeWorkApplication(CakeBaker cakeBaker){
        this.cakeBaker= cakeBaker;
    }
    public static void main(String[] args) {
        SpringApplication.run(Module1HomeWorkApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
