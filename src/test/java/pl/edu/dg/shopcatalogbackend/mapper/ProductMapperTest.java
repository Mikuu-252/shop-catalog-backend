package pl.edu.dg.shopcatalogbackend.mapper;

import org.junit.jupiter.api.Test;
import pl.edu.dg.shopcatalogbackend.dto.ProductSyncDto;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ProductMapperTest {

    private final ProductMapper productMapper = new ProductMapper();

    @Test
    void shouldMapProductDtoToProductDocumentCorrectly() {
        // Given
        ProductSyncDto dto = new ProductSyncDto();
        dto.setSubiektId(1);
        dto.setCode("GAZ_ZIEMNY");
        dto.setName("Gaz ziemny");
        dto.setDescription("Gaz ziemny");
        dto.setPriceNet(new BigDecimal("67.5"));
        dto.setPriceGross(new BigDecimal("67.5"));
        dto.setChecksum("abc123hash");
        dto.setTraits(List.of("cecha1", "cecha2"));

        // When
        ProductDocument document = productMapper.toDocument(dto);

        // Then
        assertThat(document).isNotNull();
        assertThat(document.getSubiektId()).isEqualTo(1);
        assertThat(document.getCode()).isEqualTo("GAZ_ZIEMNY");
        assertThat(document.getName()).isEqualTo("Gaz ziemny");
        assertThat(document.getDescription()).isEqualTo("Gaz ziemny");
        assertThat(document.getPriceNet()).isEqualTo(new BigDecimal("67.5"));
        assertThat(document.getPriceGross()).isEqualTo(new BigDecimal("67.5"));
        assertThat(document.getChecksum()).isEqualTo("abc123hash");
        assertThat(document.getTraits()).containsExactly("cecha1", "cecha2");
    }
}
