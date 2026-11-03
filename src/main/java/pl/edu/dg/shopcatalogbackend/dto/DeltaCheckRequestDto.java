package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class DeltaCheckRequestDto {
    private List<ProductHashDto> products;
}
