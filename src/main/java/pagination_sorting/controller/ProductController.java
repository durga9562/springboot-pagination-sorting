package pagination_sorting.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pagination_sorting.dto.APIResponse;
import pagination_sorting.entity.Product;
import pagination_sorting.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	ProductService service;
	
	@GetMapping
	public APIResponse<List<Product>> fetchAllProducts(){
		List<Product> products = service.findAllProducts();
		return new APIResponse<>(products.size(),products);
	}

	 @GetMapping("/{field}")
	    private APIResponse<List<Product>> getProductsWithSort(@PathVariable("field") String field) {
	        List<Product> allProducts = service.findProductsWithSorting(field);
	        return new APIResponse<>(allProducts.size(), allProducts);
	    }

	    @GetMapping("/pagination/{offset}/{pageSize}")
	    private APIResponse<Page<Product>> getProductsWithPagination(@PathVariable("offset") int offset, @PathVariable("pageSize") int pageSize) {
	        Page<Product> productsWithPagination = service.findProductsWithPagination(offset, pageSize);
	        return new APIResponse<>(productsWithPagination.getSize(), productsWithPagination);
	    }

	    @GetMapping("/paginationAndSort/{offset}/{pageSize}/{field}")
	    private APIResponse<Page<Product>> getProductsWithPaginationAndSort(@PathVariable("offset") int offset, @PathVariable("pageSize") int pageSize,@PathVariable("field") String field) {
	        Page<Product> productsWithPagination = service.findProductsWithPaginationAndSorting(offset, pageSize, field);
	        return new APIResponse<>(productsWithPagination.getSize(), productsWithPagination);
	    }
}
