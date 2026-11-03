package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class DeltaCheckResponseDto {
    private List<Integer> outdatedIds;
}