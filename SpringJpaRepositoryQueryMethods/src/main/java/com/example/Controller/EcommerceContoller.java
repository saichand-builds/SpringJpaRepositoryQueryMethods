package com.example.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.Model.Ecommerce;
import com.example.Service.IEcommerceService;

@Component
public class EcommerceContoller implements CommandLineRunner {

	@Autowired
	private IEcommerceService service;

	private static final Logger logger = LogManager.getLogger(EcommerceContoller.class);

	@Override
	public void run(String... args) throws Exception {
		logger.info("Application is Started");
		System.out.println("Calling Query...");

//		service.FetechProductCompany("RIO").forEach(System.out::println);

		/*List<Ecommerce> list=service.FindAllProducts("RIO", 10000.0).stream().collect(Collectors.toList());
		System.out.println(list);
		*/

//		service.FindAllProducts("RIO", 10000.0).stream().forEach(System.out::println);

//		service.FindAllProducts("RIO", 10000.0).stream().forEach(company ->{System.out.println(company);});

//		service.SearchProductName("Mobile").forEach(System.out ::println);

//		service.SearchProductName("Laptop").stream().forEach(System.out::println);

		/*List<Ecommerce>list=service.SearchProductName("TV").stream().collect(Collectors.toList());
		System.out.println(list);
			*/

		/**
		 * stream() processes elements sequentially using a single thread.
		 * parallelStream() processes elements concurrently using multiple threads from
		 * the ForkJoinPool to improve performance for large datasets.
		 */

		/**
		 * in parallelStream Collect
		 */

		// service.
		// SearchProductName("TV").parallelStream().forEach(System.out::println);

		// service.ProductCostSort().forEach(System.out::println);
		/*
		List<Ecommerce>list=service.ProductCostSort().stream().collect(Collectors.toList());
		System.out.println(list);*/

//		service.ProductCostSort().stream().forEach(cost ->{System.out.println();});

//		service.updateProductCost(45000.0, 2);

		/*Optional.of(service.updateProductCost(40000.0, 2))
		            .ifPresent(r -> System.out.println("Rows are updated"));
		*/
		/*		
				int result=service.updateProductCost(39000.0, 2);
				logger.info("Updated the Rows : { }",result);
		*/

		/*		int result=service.deleteCompany("Dell");
				logger.info("Deleted" + result);
		*/
		/*
				service.getProductNameAndCost().forEach(obj ->{
					
					logger.info("Fetech the Records");
					System.out.println(obj[0] +" "+obj[1]);
				});
		*/
		
		
		/*		service.productCompany("TIO").stream().forEach(System.out::println);
		 * 
		*/	
		List<Ecommerce>list=service.productCost(40000.0, 10000.0).stream().collect(Collectors.toList());
		
		logger.info("Product cose details ");
	//	System.out.println(list);
				for(Ecommerce productlist : list) {
					System.out.println("Product cost is "+ productlist);
				}
		
	
	}

}
