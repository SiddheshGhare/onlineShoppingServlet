package com.ss.daoImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.ss.dao.CategoryDao;
import com.ss.entity.CategoryEntity;

public class CategoryDaoImplementation implements CategoryDao {

    private Properties props = new Properties();
    private Connection conn;
    private PreparedStatement psGetAllCategory;

    public CategoryDaoImplementation() {
        try {
            props.load(getClass().getClassLoader().getResourceAsStream("application.properties"));
            String url  = props.getProperty("db_url");
            String user = props.getProperty("db_root");
            String pwd  = props.getProperty("db_pwd");

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pwd);

            psGetAllCategory = conn.prepareStatement("SELECT * FROM category");

            System.out.println("CategoryDao initialized successfully.");

        } catch (Exception e) {
            System.err.println("Failed to initialize CategoryDao.");
            e.printStackTrace();
        }
    }

    @Override
    public List<CategoryEntity> getAllCategory() {
        List<CategoryEntity> list = new ArrayList<>();
        try {
            psGetAllCategory.clearParameters();
            
            ResultSet result = psGetAllCategory.executeQuery();

            while (result.next()) {
                CategoryEntity obj = new CategoryEntity();
                obj.setCategoryId(result.getInt(1));
                obj.setName(result.getString(2));
                obj.setDescription(result.getString(3));
                list.add(obj);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}