package com.example.Service;

import java.util.List;

import com.example.Model.Ecommerce;

public interface IEcommerceService {

	public List<Ecommerce> FetechProductCompany(String company);
	
	public List<Ecommerce> FindAllProducts(String company ,double cost);
	
	public List<Ecommerce> SearchProductName(String name);
	
	public List<Ecommerce> ProductCostSort();
	
	public int updateProductCost(double cost, Integer batchid);
	
	public int deleteCompany(String company);
	
	public List<Object[]> getProductNameAndCost();
	
	public List<Ecommerce>productCompany(String company);
	
	public List<Ecommerce> productCost(double max, double min);
	

}
