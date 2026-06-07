package com.ss.entity;

public class UserEntity {
	
	
	private String username;
	private String name;
	private String email;
	private String password;
	private String city;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public UserEntity(String username, String name, String email, String password, String city) {
		super();
		this.username = username;
		this.name = name;
		this.email = email;
		this.password = password;
		this.city = city;
	}
	public UserEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
