package com.cyrus.studentmanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementSystemApplication {

    static void main(String[] args) {
        SpringApplication.run(StudentManagementSystemApplication.class, args);
    }

//    @Bean
//    public CommandLineRunner init(StudentRepository studentRepository) {
//        return args -> {
//            studentRepository.save(new Student(12887838L, "jack", "Pass@123", "jack@123@"));
//        };
//    }

}
