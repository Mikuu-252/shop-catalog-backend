package pl.edu.dg.shopcatalogbackend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductSyncDto {

    @JsonProperty("id")
    private int subiektId;

    @JsonProperty("symbol")
    private String code;
    @JsonProperty("nazwa")
    private String name;
    @JsonProperty("opis")
    private String description;
    @JsonProperty("charakterystyka")
    private String characteristics;
    @JsonProperty("grupa")
    private String group;
    @JsonProperty("cechy")
    private List<String> traits;

    @JsonProperty("zdjecie")
    private String image;

    @JsonProperty("cenaNetto")
    private BigDecimal priceNet;
    @JsonProperty("cenaBrutto")
    private BigDecimal priceGross;
    @JsonProperty("stawkaVat")
    private double vatRate;
    @JsonProperty("waluta")
    private String currency;

    @JsonProperty("stanMagazynowy")
    private double stockLevel;
    @JsonProperty("masa")
    private double weight;
    @JsonProperty("objetosc")
    private double volume;
    @JsonProperty("jednostkaMiary")
    private String unitOfMeasure;

    @JsonProperty("checksum")
    private String checksum;
}
