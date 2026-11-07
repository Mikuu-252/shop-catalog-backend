package pl.edu.dg.shopcatalogbackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import pl.edu.dg.shopcatalogbackend.dto.DeltaCheckRequestDto;
import pl.edu.dg.shopcatalogbackend.dto.DeltaCheckResponseDto;
import pl.edu.dg.shopcatalogbackend.dto.ProductSyncDto;
import pl.edu.dg.shopcatalogbackend.service.ProductSyncService;

import java.util.List;

@RestController
@RequestMapping("/api/sync/products")
@RequiredArgsConstructor
@Tag(name = "Product Sync", description = "Endpoints for synchronizing products")
public class ProductSyncController {

    private final ProductSyncService productSyncService;
    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/check-deltas")
    @Operation(summary = "Check products deltas", description = "Returns a list of product IDs that are outdated or missing in the database based on the provided product hashes.")
    public ResponseEntity<DeltaCheckResponseDto> checkDeltasHash(@RequestBody DeltaCheckRequestDto requestDto) {

        List<Integer> outdatedProductIds = productSyncService.checkDeltasHash(requestDto.getProducts());

        DeltaCheckResponseDto responseDto = new DeltaCheckResponseDto();
        responseDto.setOutdatedIds(outdatedProductIds);

        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/sync-batch")
    @Operation(summary = "Synchronize products", description = "Synchronizes the provided list of products with the database.")
    public ResponseEntity<Void> syncProducts(@RequestBody List<ProductSyncDto> productSyncDtos) {
        System.out.println(productSyncDtos);
        productSyncService.saveSyncProducts(productSyncDtos);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/trigger")
    @Operation(summary = "Trigger Manual Synchronization", description = "Triggers the manual synchronization process.")
    public ResponseEntity<String> triggerManualSync(@RequestParam(defaultValue = "127.0.0.1") String host, @RequestParam(defaultValue = "5000") int port) {
        String url = String.format("http://%s:%d/api/sync/products/trigger ", host, port);

        try{
            restTemplate.postForEntity(url, null, String.class);
            return ResponseEntity.ok("Manual synchronization triggered.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to trigger manual synchronization: " + e.getMessage());
        }
    }
}
