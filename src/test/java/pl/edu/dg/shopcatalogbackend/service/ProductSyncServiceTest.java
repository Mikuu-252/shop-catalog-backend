package pl.edu.dg.shopcatalogbackend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pl.edu.dg.shopcatalogbackend.dto.ProductHashDto;
import pl.edu.dg.shopcatalogbackend.mapper.ProductMapper;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;
import pl.edu.dg.shopcatalogbackend.repository.ProductRepository;
import service.ProductSyncService;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.Mockito.when;

public class ProductSyncServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductSyncService productSyncService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnOutdatedIdsWhenChecksumsDiffer() {
        // Given
        ProductHashDto h1 = new ProductHashDto();
        h1.setSubiektId(1);
        h1.setChecksum("hash_valid");

        ProductHashDto h2 = new ProductHashDto();
        h2.setSubiektId(2);
        h2.setChecksum("hash_new");

        ProductHashDto h3 = new ProductHashDto();
        h3.setSubiektId(3);
        h3.setChecksum("hash_missing");

        ProductDocument existing1 = new ProductDocument();
        existing1.setSubiektId(1);
        existing1.setChecksum("hash_valid");

        ProductDocument existing2 = new ProductDocument();
        existing2.setSubiektId(2);
        existing2.setChecksum("hash_old");

        // When
        when(productRepository.findBySubiektIdIn(List.of(1, 2, 3)))
                .thenReturn(List.of(existing1, existing2));

        List<Integer> outdatedIds = productSyncService.checkDeltasHash(List.of(h1, h2, h3));

        // Then
        assertThat(outdatedIds).containsExactlyInAnyOrder(2, 3);
    }
}
