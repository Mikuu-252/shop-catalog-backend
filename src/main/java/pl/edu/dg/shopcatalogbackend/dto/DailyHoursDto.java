package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

@Data
public class DailyHoursDto {

    private String dayOfWeek;
    private String openingTime;
    private String closingTime;
    private boolean isClosed;

}
