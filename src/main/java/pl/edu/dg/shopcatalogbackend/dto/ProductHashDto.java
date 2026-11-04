package pl.edu.dg.shopcatalogbackend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProductHashDto {
    @JsonProperty("subiektId")
    private int subiektId;

    @JsonProperty("checksum")
    private String checksum;
}

