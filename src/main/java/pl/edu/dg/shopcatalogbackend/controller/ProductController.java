package pl.edu.dg.shopcatalogbackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.edu.dg.shopcatalogbackend.dto.ProductDto;
import pl.edu.dg.shopcatalogbackend.dto.ProductSimpleDto;
import pl.edu.dg.shopcatalogbackend.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Product", description = "Endpoints for managing products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Get catalog products", description = "Get a paginated list of products from the catalog with optional search, group, and trait filters.")
    public ResponseEntity<Page<ProductSimpleDto>> getCatalogProducts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String group,
            @RequestParam(required = false) String trait,
            @ParameterObject Pageable pageable
    ) {
        Page<ProductSimpleDto> products = productService.getSimpleProducts(search, group, trait, pageable);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID", description = "Get product details by ID.")
    public ResponseEntity<ProductDto> getProductById(@RequestParam String id) {
        ProductDto details = productService.getProductDetail(id);
        return ResponseEntity.ok(details);
    }

    @GetMapping("/groups")
    @Operation(summary = "Get all product groups", description = "Get a list of all unique product groups.")
    public ResponseEntity<List<String>> getAllGroups() {
        List<String> groups = productService.getAllGroups();
        return ResponseEntity.ok(groups);
    }

    @GetMapping("/traits")
    @Operation(summary = "Get available traits", description = "Get a list of all unique product traits. If a group is specified, only traits for that group will be returned.")
    public ResponseEntity<List<String>> getTraitsByGroup(@RequestParam(required = false) String group) {
        List<String> traits = productService.getTraitsByGroup(group);
        return ResponseEntity.ok(traits);
    }
}