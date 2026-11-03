package pl.edu.dg.shopcatalogbackend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends MongoRepository<ProductDocument, String> {

    Optional<ProductDocument> findBySubiektId(int subiektId);

    List<ProductDocument> findBySubiektIdIn(Collection<Integer> subiektId);
}
