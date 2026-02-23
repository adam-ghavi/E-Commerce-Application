package com.app.controllers;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.app.config.AppConstants;
import com.app.payloads.UserDTO;
import com.app.payloads.UserResponse;
import com.app.services.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api")
@SecurityRequirement(name = "E-Commerce Application")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping("/admin/users")
	public ResponseEntity<UserResponse> getUsers(
			@RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
			@RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
			@RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_USERS_BY, required = false) String sortBy,
			@RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR, required = false) String sortOrder) {

		UserResponse userResponse = userService.getAllUsers(pageNumber, pageSize, sortBy, sortOrder);

		return new ResponseEntity<UserResponse>(userResponse, HttpStatus.FOUND);
	}

	@GetMapping("/public/users/{userId}")
	public ResponseEntity<UserDTO> getUser(@PathVariable Long userId) {
		UserDTO user = userService.getUserById(userId);

		return new ResponseEntity<UserDTO>(user, HttpStatus.FOUND);
	}

	@PutMapping("/public/users/{userId}")
	public ResponseEntity<UserDTO> updateUser(@RequestBody UserDTO userDTO, @PathVariable Long userId) {
		UserDTO updatedUser = userService.updateUser(userId, userDTO);

		return new ResponseEntity<UserDTO>(updatedUser, HttpStatus.OK);
	}

	@DeleteMapping("/admin/users/{userId}")
	public ResponseEntity<String> deleteUser(@PathVariable Long userId) {
		String status = userService.deleteUser(userId);

		return new ResponseEntity<String>(status, HttpStatus.OK);
	}

	@PutMapping("/public/users/{userId}/add-balance")
	public ResponseEntity<UserDTO> addUserBalance(@PathVariable Long userId, @RequestBody BigDecimal amount) {
		try {
			UserDTO updatedUser = userService.addBalance(userId, amount);
			return new ResponseEntity<UserDTO>(updatedUser, HttpStatus.OK);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, e.toString());
		}
	}

	@PutMapping("/public/users/{userId}/subtract-balance")
	public ResponseEntity<UserDTO> subtractUserBalance(@PathVariable Long userId, @RequestBody BigDecimal amount) {
		try {
			UserDTO updatedUser = userService.subtractBalance(userId, amount);
			return new ResponseEntity<UserDTO>(updatedUser, HttpStatus.OK);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, e.toString());
		}
	}
}
