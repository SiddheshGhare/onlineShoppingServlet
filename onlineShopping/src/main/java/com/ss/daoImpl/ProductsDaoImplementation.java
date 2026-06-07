package com.ss.daoImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.ss.dao.ProductDao;
import com.ss.entity.ProductEntity;

public class ProductsDaoImplementation implements ProductDao {
	
	private Properties props = new Properties();
    private Connection con;
    private PreparedStatement getProductByCategoryPs;
	public ProductsDaoImplementation() {
        try {
            props.load(getClass().getClassLoader().getResourceAsStream("application.properties"));
            String url = props.getProperty("db_url");
            String user = props.getProperty("db_root");
            String pwd = props.getProperty("db_pwd");
            
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pwd);
            getProductByCategoryPs=con.prepareStatement("select * from products where categoryId=?");
          
            
            System.out.println("Database initialization completed successfully.");
            
        } catch (Exception e) {
            System.err.println("Failed to initialize database connection or statements.");
            e.printStackTrace(); 
        }
    }
	
	
	
	

	@Override
	public List<ProductEntity> getCategoryProductsById(int categoryId) {
		
		try {
			getProductByCategoryPs.clearParameters();
			getProductByCategoryPs.setInt(1, categoryId);
			
			ResultSet res = getProductByCategoryPs.executeQuery();
			
			List<ProductEntity> productList = new ArrayList<>();
			while(res.next()) {
				
				ProductEntity pro = new ProductEntity();
				pro.setCategoryId(res.getInt("categoryId"));
				pro.setProductId(res.getInt("productId"));
				pro.setProductName(res.getString("name"));
				pro.setProductPrice(res.getFloat("price"));
				pro.setProductImage(res.getString("image"));
				
				productList.add(pro);
				
			}
			return productList;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return null;
	}

}
