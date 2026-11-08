package pl.edu.dg.shopcatalogbackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.edu.dg.shopcatalogbackend.dto.SiteSettingsDto;
import pl.edu.dg.shopcatalogbackend.mapper.SiteSettingsMapper;
import pl.edu.dg.shopcatalogbackend.model.SiteSettingsDocument;
import pl.edu.dg.shopcatalogbackend.repository.SiteSettingsRepository;

@Service
@RequiredArgsConstructor
public class SiteSettingsService {

    private final SiteSettingsRepository siteSettingsRepository;
    private final SiteSettingsMapper siteSettingsMapper;
    private static final String SITE_SETTINGS_ID = "SITE_SETTINGS";

    public SiteSettingsDto getSiteSettings() {
        SiteSettingsDocument document = siteSettingsRepository.findById(SITE_SETTINGS_ID)
                .orElseGet(() -> {
                    SiteSettingsDocument newDocument = new SiteSettingsDocument();
                    return siteSettingsRepository.save(newDocument);
                });
        return siteSettingsMapper.toDto(document);
    }

    public SiteSettingsDto updateSiteSettings(SiteSettingsDto siteSettingsDto) {
        SiteSettingsDocument document = siteSettingsRepository.findById(SITE_SETTINGS_ID)
                .orElse(new SiteSettingsDocument());

        siteSettingsMapper.updateDocumentFromDto(document, siteSettingsDto);

        SiteSettingsDocument updatedDocument = siteSettingsRepository.save(document);
        return siteSettingsMapper.toDto(updatedDocument);
    }

}
