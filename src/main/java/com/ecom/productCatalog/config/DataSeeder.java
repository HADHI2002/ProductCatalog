package com.ecom.productCatalog.config;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.condition.ProducesRequestCondition;

import com.ecom.productCatalog.model.Category;
import com.ecom.productCatalog.model.Product;
import com.ecom.productCatalog.repository.CategoryRepository;
import com.ecom.productCatalog.repository.Productrepository;

@Component
public class DataSeeder implements CommandLineRunner {
	
	private final Productrepository productrepository;
	private final CategoryRepository categoryRepository;
	
	public DataSeeder(Productrepository productrepository,CategoryRepository categoryRepository) {
		this.categoryRepository=categoryRepository;
		this.productrepository=productrepository;
	}
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		//clear all existing data
		productrepository.deleteAll();
		categoryRepository.deleteAll();
					
		//Create Categories
		Category electronics=new Category();
		electronics.setName("Electronics");
		
		Category clothing= new Category();
		clothing.setName("Clothing");
		
		Category home= new Category();
		home.setName("Home and Kitchen");
		
		categoryRepository.saveAll(Arrays.asList(electronics,clothing,home));
		
		//Create Product
		Product phone=new Product();
		phone.setName("SmartPhone");
		phone.setDescription("Latest mode smartphine with amazing features");
		phone.setImageUrl("https://placehold.co/600x400");
		phone.setPrice(699.99);
		phone.setCategory(electronics);
		
		Product laptop=new Product();
		laptop.setName("Laptop");
		laptop.setDescription("High performance Laptop for work and play");
		laptop.setImageUrl("https://placehold.co/600x400");
		laptop.setPrice(999.99);
		laptop.setCategory(electronics);
		
		Product jacket=new Product();
		jacket.setName("Jacket");
		jacket.setDescription("Warm and cozy jacket for winter");
		jacket.setImageUrl("https://placehold.co/600x400");
		jacket.setPrice(129.99);
		jacket.setCategory(clothing);
		
		Product blender=new Product();
		blender.setName("Blender");
		blender.setDescription("High speed blender for smoothies and more");
		blender.setImageUrl("https://placehold.co/600x400");
		blender.setPrice(89.99);
		blender.setCategory(home);
		
		productrepository.saveAll(Arrays.asList(phone, laptop, jacket, blender));
		
	}
}
