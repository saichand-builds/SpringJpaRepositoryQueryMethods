package com.example.ServiceImple;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Model.Ecommerce;
import com.example.Repo.IEcommerceRepo;
import com.example.Service.IEcommerceService;

@Service("EcommerceServiceImple")
public class EcommerceServiceImple implements IEcommerceService {

	@Autowired
	private IEcommerceRepo Repo;

	private static final Logger logger = LogManager.getLogger(EcommerceServiceImple.class);

	/*	@Override
		public List<Ecommerce> FetechProductCompany(String company) {
			return Repo.searchProductCompany(company);
		}
	*/
	/*@Override
	public List<Ecommerce> FindAllProducts(String company, double cost) {
		return Repo.findProducts(company, cost);
	}*/

	/*@Override
	public List<Ecommerce> SearchProductName(String name) {
		return Repo.SearchProductName(name);
	}*/

	/*@Override
	public List<Ecommerce> ProductCostSort() {
		return Repo.getProductSorted();
	}*/

	/*	@Override
		@Transactional
		public int updateProductCost(double cost, Integer batchid) {
	
			logger.info("Repo is called");
	
			return Repo.UpdateprodCost(cost, batchid);
		}
	*/

	/*	@Override
		@Transactional
		public int deleteCompany(String company) {
	
			logger.info("Delete Query is Started for Company ( ) " + company);
	
			int rows = Repo.deleteCompany(company);
			logger.info("Row is deleted ", rows);
			return rows;
		}
		*/
	
		
	/*@Override
	public List<Object[]> getProductNameAndCost() {
		return Repo.getProdNameAndCost();
	}*/
	
	
	/*	@Override
		public List<Ecommerce> productCompany(String company) {
			return Repo.productCompany(company);
		}*/
	
	@Override
	public List<Ecommerce> productCost(double max, double min) {
		// TODO Auto-generated method stub
		return Repo.productCost(min, max);
	}
	
}

