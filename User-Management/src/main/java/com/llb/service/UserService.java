package com.llb.service;

import java.util.List;

import com.llb.entity.User;

public interface UserService {

	User addUser(User user);
	
	List<User> addUsers(List<User> users);

	List<User> getUsers();
	
	User getUserById(Integer id);

	User updateUser(User user ,Integer id);

	void deleteUser(Integer id);

}
