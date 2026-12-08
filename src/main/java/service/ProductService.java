package service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import org.bson.types.ObjectId;

import dto.ProductRequestDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import model.Product;
import repository.ProductRepository;
import util.ProductUtil;

@ApplicationScoped
public class ProductService {

	@Inject
	private Validator validate;
	
	@Inject
	private ProductRepository productRepo;
	
	public Product createProduct(Product product) {
		Objects.requireNonNull(product, "Product is required");
		Set<ConstraintViolation<Product>> violations = validate.validate(product);
		
		if(!violations.isEmpty()) {
			throw new ConstraintViolationException(violations);
		}
		productRepo.insert(product);
		return product;
	}
	
	public List<Product> getProducts(String name){
		return productRepo.getProducts(name);
	}
	
	public Optional<Product> getProductById(ObjectId id){
		return productRepo.getProductById(id);
	}
	
	public Optional<Product> updateProductById(ObjectId id, ProductRequestDto request){
		Product product = ProductUtil.dtoToProduct(request);
		return productRepo.updateById(id, product);
	}
	
	public Optional<Product> deleteByProductId(ObjectId id){
		return productRepo.deleteById(id);
	}
}
