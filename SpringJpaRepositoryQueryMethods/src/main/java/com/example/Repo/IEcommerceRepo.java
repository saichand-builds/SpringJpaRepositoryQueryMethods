package com.example.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.Model.Ecommerce;

public interface IEcommerceRepo extends JpaRepository<Ecommerce, Integer> {
	
//	@Query("FROM Ecommerce WHERE prodCompany=?1")

	@Query("SELECT e FROM Ecommerce e  WHERE e.prodCompany=?1")
	public List<Ecommerce> searchProductCompany(String company);
	
	
	@Query("SELECT e FROM Ecommerce e WHERE e.prodCompany=?1 and e.prodCost > ?2")
	public List<Ecommerce> findProducts (String company, double cost);
	
	
	@Query("SELECT e FROM Ecommerce e WHERE e.prodName LIKE %?1% ")
	public List<Ecommerce> SearchProductName(String name);
	
	@Query("SELECT e FROM Ecommerce e ORDER BY e.prodCost DESC")
	public List<Ecommerce>getProductSorted();
	
	@Modifying
	@Query("UPDATE Ecommerce e set e.prodCost=?1 WHERE e.batchID=?2")
	int UpdateprodCost(double cost, Integer batch);
	
	@Modifying
	@Query("DELETE FROM Ecommerce e WHERE  e.prodCompany=?1")
	int deleteCompany(String company);

	@Query("SELECT e.prodName,e.prodCost FROM Ecommerce e")
	List<Object[]> getProdNameAndCost();
	
	
	@Query("SELECT e FROM  Ecommerce e  WHERE prodCompany=:company")
	public List<Ecommerce> productCompany(@Param("company")  String company);
	
	@Query("SELECT e FROM Ecommerce e WHERE e.prodCost>=?1 AND prodCost<=?2")
		public List<Ecommerce> productCost(double min ,double max);
	
	
	}
