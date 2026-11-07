package pl.edu.dg.shopcatalogbackend.mapper;

import org.junit.jupiter.api.Test;
import pl.edu.dg.shopcatalogbackend.dto.ProductDto;
import pl.edu.dg.shopcatalogbackend.dto.ProductSimpleDto;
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

    @Test
    void shouldMapProductDocumentToProductSimpleDtoCorrectly() {
        // Given
        ProductDocument document = new ProductDocument();
        document.setId("mongo_id_123");
        document.setName("Gaz ziemny");
        document.setImage("gaz.jpg");
        document.setPriceGross(new BigDecimal("82.02"));
        document.setCurrency("PLN");
        document.setStockLevel(150.0);
        document.setUnitOfMeasure("m3");

        // When
        ProductSimpleDto simpleDto = productMapper.toSimpleDto(document);

        // Then
        assertThat(simpleDto).isNotNull();
        assertThat(simpleDto.getId()).isEqualTo("mongo_id_123");
        assertThat(simpleDto.getName()).isEqualTo("Gaz ziemny");
        assertThat(simpleDto.getImage()).isEqualTo("gaz.jpg");
        assertThat(simpleDto.getPriceGross()).isEqualByComparingTo(new BigDecimal("82.02"));
        assertThat(simpleDto.getCurrency()).isEqualTo("PLN");
        assertThat(simpleDto.getStockLevel()).isEqualTo(150.0);
        assertThat(simpleDto.getUnitOfMeasure()).isEqualTo("m3");
    }

    @Test
    void shouldMapProductDocumentToProductDetailDtoCorrectly() {
        // Given
        ProductDocument document = new ProductDocument();
        document.setId("mongo_id_123");
        document.setCode("GAZ_ZIEMNY");
        document.setName("Gaz ziemny");
        document.setDescription("Gaz ziemny");
        document.setCharacteristics("Cechy gazu ziemnego");
        document.setGroup("Paliwa");
        document.setTraits(List.of("cecha1", "cecha2"));
        document.setImage("gaz.jpg");
        document.setPriceNet(new BigDecimal("67.5"));
        document.setPriceGross(new BigDecimal("82.02"));
        document.setVatRate(23);
        document.setCurrency("PLN");
        document.setStockLevel(150.0);
        document.setWeight(0.0);
        document.setVolume(0.0);
        document.setUnitOfMeasure("m3");

        // When
        ProductDto productDto = productMapper.toProductDto(document);

        // Then
        assertThat(productDto).isNotNull();
        assertThat(productDto.getId()).isEqualTo("mongo_id_123");
        assertThat(productDto.getCode()).isEqualTo("GAZ_ZIEMNY");
        assertThat(productDto.getName()).isEqualTo("Gaz ziemny");
        assertThat(productDto.getDescription()).isEqualTo("Gaz ziemny");
        assertThat(productDto.getCharacteristics()).isEqualTo("Cechy gazu ziemnego");
        assertThat(productDto.getGroup()).isEqualTo("Paliwa");
        assertThat(productDto.getTraits()).containsExactly("cecha1", "cecha2");
        assertThat(productDto.getImage()).isEqualTo("gaz.jpg");
        assertThat(productDto.getPriceNet()).isEqualByComparingTo(new BigDecimal("67.5"));
        assertThat(productDto.getPriceGross()).isEqualByComparingTo(new BigDecimal("82.02"));
        assertThat(productDto.getVatRate()).isEqualTo(23);
        assertThat(productDto.getCurrency()).isEqualTo("PLN");
        assertThat(productDto.getStockLevel()).isEqualTo(150.0);
        assertThat(productDto.getWeight()).isEqualTo(0.0);
        assertThat(productDto.getVolume()).isEqualTo(0.0);
        assertThat(productDto.getUnitOfMeasure()).isEqualTo("m3");
    }
}
