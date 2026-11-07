package pl.edu.dg.shopcatalogbackend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "products")
public class ProductDocument {
    @Id
    private String id;

    private int subiektId;
    private String code;
    private String name;
    private String description;
    private String characteristics;
    private String group;
    private List<String> traits;

    private String image;

    private BigDecimal priceNet;
    private BigDecimal priceGross;
    private double vatRate;
    private String currency;

    private double stockLevel;
    private double weight;
    private double volume;
    private String unitOfMeasure;
    
    private String checksum;
}
