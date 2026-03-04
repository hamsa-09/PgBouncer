package com.example.pgbouncer;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class HelloController {

    private final UserRepository userRepository;

    public HelloController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Spring Boot + PgBouncer + PostgreSQL working!";
    }

    @PostMapping("/users")
    public UserEntity addUser(@RequestParam String name) {
        return userRepository.save(new UserEntity(name));
    }

    @GetMapping("/users")
    public List<UserEntity> getUsers() {
        return userRepository.findAll();
    }
}