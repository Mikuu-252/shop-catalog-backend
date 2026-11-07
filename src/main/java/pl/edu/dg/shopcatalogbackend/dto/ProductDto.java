package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductDto {

    private String id;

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
}
