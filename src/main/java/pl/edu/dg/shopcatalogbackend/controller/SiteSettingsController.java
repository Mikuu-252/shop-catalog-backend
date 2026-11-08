package pl.edu.dg.shopcatalogbackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.edu.dg.shopcatalogbackend.dto.SiteSettingsDto;
import pl.edu.dg.shopcatalogbackend.service.SiteSettingsService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/settings")
@Tag(name = "Site Settings", description = "Endpoints for managing site settings")
public class SiteSettingsController {

    private final SiteSettingsService siteSettingsService;

    @GetMapping
    @Operation(summary = "Get site settings", description = "Retrieves the current site settings")
    public ResponseEntity<SiteSettingsDto> getSiteSettingsService() {
        return ResponseEntity.ok(siteSettingsService.getSiteSettings());
    }

    @PutMapping
    @Operation(summary = "Update site settings", description = "Updates the site settings with the provided data")
    public ResponseEntity<SiteSettingsDto> updateSiteSettings(@RequestBody SiteSettingsDto siteSettingsDto) {
        SiteSettingsDto updatedSettings = siteSettingsService.updateSiteSettings(siteSettingsDto);
        return ResponseEntity.ok(updatedSettings);
    }
}
