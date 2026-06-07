package com.ss.dao;

import com.ss.entity.UserEntity;
import com.ss.exception.UserException;


public interface UserDao {
	public boolean registerUser(UserEntity objEntity) throws UserException;
	public UserEntity userDetail(String username) throws UserException;
	public boolean removeUser(String username) throws UserException;
	public UserEntity login(String username, String password) throws UserException;
}
