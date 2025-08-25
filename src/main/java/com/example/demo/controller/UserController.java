package com.example.demo.controller;

import java.util.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.*;
@RestController
@RequestMapping("/users")
public class UserController {

	private List<User> users = new ArrayList();
	
	
	public UserController() {
		users.add(new User(1,"Alice"));
		users.add(new User(2,"Bob"));
		users.add(new User(3,"three"));
		
	}
	
	@GetMapping
	public List<User> getAllUsers() {
		return users;
	}
	
	@GetMapping("/{id}")
	public User getUserById(@PathVariable int id) {
		return users.stream()
				.filter(u->u.getId()==id)
				.findFirst()
				.orElseThrow(()->new UserNotFoundException("User with id" + id + "not found"));
	}
}
