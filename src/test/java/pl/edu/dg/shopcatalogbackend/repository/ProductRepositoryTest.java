package pl.edu.dg.shopcatalogbackend.repository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataMongoTest
public class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    private ProductDocument savedProduct;

    @AfterEach
    void tearDown() {
        if (savedProduct != null && savedProduct.getId() != null) {
            productRepository.delete(savedProduct);
        }
    }

    @Test
    void shouldSaveAndFindProductInDatabase() {
        // Given
        ProductDocument product = new ProductDocument();
        product.setSubiektId(999);
        product.setCode("TEST_SYMBOL");
        product.setName("Test product");
        product.setChecksum("dummy_hash_12345");

        // When
        savedProduct = productRepository.save(product);

        // Then
        List<ProductDocument> products = productRepository.findAll();
        assertThat(products).isNotEmpty();
        assertThat(products).anyMatch(p -> p.getCode().equals("TEST_SYMBOL")
                && p.getChecksum().equals("dummy_hash_12345"));
    }
}
