package pl.edu.dg.shopcatalogbackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.edu.dg.shopcatalogbackend.dto.ProductDto;
import pl.edu.dg.shopcatalogbackend.dto.ProductHashDto;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;
import pl.edu.dg.shopcatalogbackend.repository.ProductRepository;
import pl.edu.dg.shopcatalogbackend.mapper.ProductMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductSyncService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<Integer> checkDeltasHash(List<ProductHashDto> productHashDtos) {
        if (productHashDtos == null || productHashDtos.isEmpty()) {
            return List.of();
        }

        List<Integer> subiektIds = productHashDtos.stream().map(ProductHashDto::getSubiektId).toList();

        Map<Integer, String> existingProducts = productRepository.findBySubiektIdIn(subiektIds).stream()
                .collect(Collectors.toMap(ProductDocument::getSubiektId, ProductDocument::getChecksum));

        List<Integer> outdatedProducts = new ArrayList<>();

        for (ProductHashDto productHashDto : productHashDtos) {
            String existingChecksum = existingProducts.get(productHashDto.getSubiektId());

            if (existingChecksum == null || !existingChecksum.equals(productHashDto.getChecksum())) {
                outdatedProducts.add(productHashDto.getSubiektId());
            }
        }

        return outdatedProducts;
    }

    public void saveSyncProducts(List<ProductDto> productDtos) {
        if (productDtos == null || productDtos.isEmpty()) {
            return;
        }

        List<ProductDocument> productsToSave = new ArrayList<>();

        for (ProductDto productDto : productDtos) {
            ProductDocument productDocument = productMapper.toDocument(productDto);

            productRepository.findBySubiektId(productDocument.getSubiektId())
                    .ifPresent(existingProduct -> productDocument.setId(existingProduct.getId()));

            productsToSave.add(productDocument);
        }

        productRepository.saveAll(productsToSave);
    }
}
