package pl.edu.dg.shopcatalogbackend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;

@Repository
public interface ProductRepository extends MongoRepository<ProductDocument, String> {
}
