package com.ss.dao;

import java.util.List;

import com.ss.entity.ProductEntity;

public interface ProductDao {
	public List<ProductEntity> getCategoryProductsById(int categoryId);

}
