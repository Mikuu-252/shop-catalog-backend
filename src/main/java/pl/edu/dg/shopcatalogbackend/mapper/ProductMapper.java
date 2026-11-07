package pl.edu.dg.shopcatalogbackend.mapper;

import org.springframework.stereotype.Component;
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
}
