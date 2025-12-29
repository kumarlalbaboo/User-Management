package com.llb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.llb.entity.User;
import com.llb.exception.ResourceNotFoundException;
import com.llb.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public User addUser(User user) {
		return userRepository.save(user);
	}
	
	@Override
	public List<User> addUsers(List<User> users) {
		
		List<User> user = users.stream().map(dto -> {
			User user1 = new User();
			user1.setName(dto.getName());
			user1.setAge(dto.getAge());
			return user1;
		}).toList();

		return userRepository.saveAll(user);
	}

	@Override
	public List<User> getUsers() {
		return userRepository.findAll();
	}
	
	@Override
	public User getUserById(Integer id) {
		
		User user = userRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("User Not Found with id: "+id));
		
		return new User(user.getId(), user.getName(), user.getAge());
	}


	@Override
	public User updateUser(User user, Integer id) {
		User userExisting = userRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("User Not Found with id: "+id));
		
		userExisting.setName(user.getName());
		userExisting.setAge(user.getAge());
		
		userExisting = userRepository.save(userExisting);
		
		return new User(userExisting.getId(), userExisting.getName(), userExisting.getAge());
	}

	@Override
	public void deleteUser(Integer id) {
		
		if(!userRepository.existsById(id)) {
			throw new ResourceNotFoundException("User not found with id: "+id);
		}
		
		userRepository.deleteById(id);
	}

}
