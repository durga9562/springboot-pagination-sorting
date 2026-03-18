package pagination_sorting.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import pagination_sorting.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
