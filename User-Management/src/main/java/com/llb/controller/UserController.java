package com.llb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.llb.entity.User;
import com.llb.repository.UserRepository;
import com.llb.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;
	
	@Autowired
	private UserService userService;

    UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
	
	@PostMapping("/add_user")
	public User addUser(@RequestBody User user) {
		return userService.addUser(user);
	}
	
	@PostMapping("/add_users")
	public List<User> addUser(@RequestBody List<User> users) {
		return userService.addUsers(users);
	}
	
	@GetMapping("/get_users")
	public List<User> getUsers(){
		return userService.getUsers();
				
	}
	
	@GetMapping("/get_user/{id}")
	public User getUserById(@PathVariable Integer id) {
		 return userService.getUserById(id);
	}
	
	@PutMapping("/update_user/{id}")
	public User updateUser(@RequestBody User user, @PathVariable Integer id) {
		return userService.updateUser(user, id);
	}
	
	@DeleteMapping("/delete_user/{id}")
	public void deleteUser(@PathVariable Integer id) {
		userService.deleteUser(id);
	}

	
}
