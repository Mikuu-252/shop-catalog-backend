package pl.edu.dg.shopcatalogbackend.model;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import pl.edu.dg.shopcatalogbackend.dto.DailyHoursDto;

import java.util.List;

@Document(collection = "site_settings")
@Data
public class SiteSettingsDocument {

    private String id = "SITE_SETTINGS";

    private String storeName;
    private String address;
    private List<DailyHoursDto> openingHours;

    private String siteLogoUrl;
    private String siteFaviconUrl;

    private String contactEmail;
    private String contactPhone;

    private String facebookUrl;
}
