package pl.edu.dg.shopcatalogbackend.mapper;

import org.springframework.stereotype.Component;
import pl.edu.dg.shopcatalogbackend.dto.ProductDto;
import pl.edu.dg.shopcatalogbackend.dto.ProductSimpleDto;
import pl.edu.dg.shopcatalogbackend.dto.ProductSyncDto;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;

@Component
public class ProductMapper {

    public ProductDocument toDocument(ProductSyncDto dto) {
        if (dto == null) {
            return null;
        }

        ProductDocument document = new ProductDocument();

        document.setSubiektId(dto.getSubiektId());
        document.setCode(dto.getCode());
        document.setName(dto.getName());
        document.setDescription(dto.getDescription());
        document.setCharacteristics(dto.getCharacteristics());
        document.setGroup(dto.getGroup());
        document.setTraits(dto.getTraits());
        document.setImage(dto.getImage());
        document.setPriceNet(dto.getPriceNet());
        document.setPriceGross(dto.getPriceGross());
        document.setVatRate(dto.getVatRate());
        document.setCurrency(dto.getCurrency());
        document.setStockLevel(dto.getStockLevel());
        document.setWeight(dto.getWeight());
        document.setVolume(dto.getVolume());
        document.setUnitOfMeasure(dto.getUnitOfMeasure());
        document.setChecksum(dto.getChecksum());

        return document;
    }

    public ProductSimpleDto toSimpleDto(ProductDocument document) {
        if (document == null) {
            return null;
        }

        ProductSimpleDto dto = new ProductSimpleDto();

        dto.setId(document.getId());
        dto.setName(document.getName());
        dto.setImage(document.getImage());
        dto.setPriceGross(document.getPriceGross());
        dto.setCurrency(document.getCurrency());
        dto.setStockLevel(document.getStockLevel());
        dto.setUnitOfMeasure(document.getUnitOfMeasure());

        return dto;
    }

    public ProductDto toProductDto(ProductDocument document) {
        if (document == null) {
            return null;
        }

        ProductDto dto = new ProductDto();

        dto.setId(document.getId());
        dto.setCode(document.getCode());
        dto.setName(document.getName());
        dto.setDescription(document.getDescription());
        dto.setCharacteristics(document.getCharacteristics());
        dto.setGroup(document.getGroup());
        dto.setTraits(document.getTraits());
        dto.setImage(document.getImage());
        dto.setPriceNet(document.getPriceNet());
        dto.setPriceGross(document.getPriceGross());
        dto.setVatRate(document.getVatRate());
        dto.setCurrency(document.getCurrency());
        dto.setStockLevel(document.getStockLevel());
        dto.setWeight(document.getWeight());
        dto.setVolume(document.getVolume());
        dto.setUnitOfMeasure(document.getUnitOfMeasure());

        return dto;
    }
}
