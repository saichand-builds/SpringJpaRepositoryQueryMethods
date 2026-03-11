package com.example.Model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Ecommerce implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer batchID;
	@Column(length = 20, name = "Product_Name")
	private String prodName;
	@Column(length = 30, name = "Product_Cost")
	private double prodCost;
	@Column(length = 20, name = "Product_Company")
	private String prodCompany;

}
