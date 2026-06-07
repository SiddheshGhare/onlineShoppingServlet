package com.ss.daoImpl;

import java.io.FileInputStream;
import com.ss.exception.UserException; 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import com.ss.dao.UserDao;

import com.ss.entity.UserEntity;


public class UserDaoImplementation implements UserDao {

    private Properties props = new Properties();
    private Connection conn;
    private PreparedStatement psRegister;
    private PreparedStatement psUserdetail;
    private PreparedStatement psRemove;
    private PreparedStatement psLogin;

    public UserDaoImplementation() {
        try {
            props.load(getClass().getClassLoader().getResourceAsStream("application.properties"));
            String url = props.getProperty("db_url");
            String user = props.getProperty("db_root");
            String pwd = props.getProperty("db_pwd");
            
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pwd);
            
          
            psRegister = conn.prepareStatement("insert into users values(?,?,?,?,?)");
            psUserdetail = conn.prepareStatement("select * from users where username=?");
            
            psLogin = conn.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
            psRemove = conn.prepareStatement("delete from users where username=?");
            
            System.out.println("Database initialization completed successfully.");
            
        } catch (Exception e) {
            System.err.println("Failed to initialize database connection or statements.");
            e.printStackTrace(); 
        }
    }

    @Override
    public boolean registerUser(UserEntity obj) throws UserException {
        try {
            psRegister.clearParameters();
            psRegister.setString(1, obj.getUsername());
            psRegister.setString(2, obj.getPassword());
            psRegister.setString(3, obj.getName());
            psRegister.setString(4, obj.getEmail());
            psRegister.setString(5, obj.getCity());
            
            psRegister.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace(); 
            throw new UserException("Failed to register user"+ e); 
        }
    }

    @Override
    public UserEntity userDetail(String username) throws UserException {
    	try {
    		UserEntity obj=new UserEntity();
			psUserdetail.clearParameters();
			psUserdetail.setString(1, username);
			ResultSet result = psUserdetail.executeQuery();
			if(result.next()) {
				obj.setUsername(result.getString(1));
				obj.setPassword(result.getString(2));
				obj.setName(result.getString(3));
				obj.setEmail(result.getString(4));
				obj.setCity(result.getString(5));
				
			}
			
			return obj;
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
        return null;
    }

    @Override
    public boolean removeUser(String username) throws UserException {
        // TODO Auto-generated method stub
    	try {
			psRemove.clearParameters();
			psRemove.setString(1, username);
			psRemove.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	
    	
    		
        return false;
    }

    @Override
    public UserEntity login(String username, String password) throws UserException {
        try {
            
            psLogin.setString(1, username);
            psLogin.setString(2, password);
            
            ResultSet result = psLogin.executeQuery();
            
            if (result.next()) {
                UserEntity obj = new UserEntity();
                obj.setUsername(result.getString(1));
                obj.setPassword(result.getString(2));
                obj.setName(result.getString(3));
                obj.setEmail(result.getString(4));
                obj.setCity(result.getString(5));
                return obj; // ✅ login successful
            } 

        } catch (SQLException e) {
            throw new UserException("Login failed: " + e.getMessage());
        }
        return null;
    }

}