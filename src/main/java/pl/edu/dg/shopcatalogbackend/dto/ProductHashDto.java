package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

@Data
public class ProductHashDto {
    private int subiektId;
    private String checksum;
}

