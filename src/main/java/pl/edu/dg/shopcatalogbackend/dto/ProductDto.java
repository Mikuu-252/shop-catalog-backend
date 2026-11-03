package pl.edu.dg.shopcatalogbackend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ProductDto {

    @JsonProperty("id")
    private int subiektId;

    private String code;
    private String name;
    private String description;
    private String characteristics;
    private String group;
    private List<String> traits;

    private String image;

    private double priceNet;
    private double priceGross;
    private double vatRate;
    private String currency;

    private double stockLevel;
    private double weight;
    private double volume;
    private String unitOfMeasure;

    private String checksum;
}
