package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductSimpleDto {

    private String id;

    private String name;
    private String image;

    private BigDecimal priceGross;
    private String currency;

    private double stockLevel;
    private String unitOfMeasure;
}
