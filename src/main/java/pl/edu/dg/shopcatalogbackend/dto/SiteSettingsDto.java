package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class SiteSettingsDto {
    private String storeName;
    private String address;
    private List<DailyHoursDto> openingHours;

    private String siteLogoUrl;
    private String siteFaviconUrl;

    private String contactEmail;
    private String contactPhone;

    private String facebookUrl;
}
