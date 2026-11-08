package pl.edu.dg.shopcatalogbackend.mapper;

import org.springframework.stereotype.Component;
import pl.edu.dg.shopcatalogbackend.dto.SiteSettingsDto;
import pl.edu.dg.shopcatalogbackend.model.SiteSettingsDocument;

@Component
public class SiteSettingsMapper {

    public SiteSettingsDto toDto(SiteSettingsDocument document) {

        if(document == null) {
            return null;
        }

        SiteSettingsDto dto = new SiteSettingsDto();
        dto.setStoreName(document.getStoreName());
        dto.setAddress(document.getAddress());
        dto.setOpeningHours(document.getOpeningHours());
        dto.setSiteLogoUrl(document.getSiteLogoUrl());
        dto.setSiteFaviconUrl(document.getSiteFaviconUrl());
        dto.setContactEmail(document.getContactEmail());
        dto.setContactPhone(document.getContactPhone());
        dto.setFacebookUrl(document.getFacebookUrl());

        return dto;
    }

    public void updateDocumentFromDto(SiteSettingsDocument document, SiteSettingsDto dto) {

        if(document == null || dto == null) {
            return;
        }

        document.setStoreName(dto.getStoreName());
        document.setAddress(dto.getAddress());
        document.setOpeningHours(dto.getOpeningHours());
        document.setSiteLogoUrl(dto.getSiteLogoUrl());
        document.setSiteFaviconUrl(dto.getSiteFaviconUrl());
        document.setContactEmail(dto.getContactEmail());
        document.setContactPhone(dto.getContactPhone());
        document.setFacebookUrl(dto.getFacebookUrl());
    }
}
