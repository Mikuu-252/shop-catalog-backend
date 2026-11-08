package pl.edu.dg.shopcatalogbackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import pl.edu.dg.shopcatalogbackend.dto.ProductDto;
import pl.edu.dg.shopcatalogbackend.dto.ProductSimpleDto;
import pl.edu.dg.shopcatalogbackend.mapper.ProductMapper;
import pl.edu.dg.shopcatalogbackend.model.ProductDocument;
import pl.edu.dg.shopcatalogbackend.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final MongoTemplate mongoTemplate;
    private final ProductMapper productMapper;

    public Page<ProductSimpleDto> getSimpleProducts(String search, String group, String trait, Pageable pageable) {
        Query query = new Query();
        List<Criteria> criteriaList = new ArrayList<>();

        if (search != null && !search.isEmpty()) {
            Criteria searchCriteria = new Criteria().orOperator(
                    Criteria.where("name").regex(search, "i"),
                    Criteria.where("code").regex(search, "i")
            );
            criteriaList.add(searchCriteria);
        }

        if (group != null && !group.isEmpty()) {
            criteriaList.add(Criteria.where("group").is(group));
        }

        if (trait != null && !trait.isEmpty()) {
            criteriaList.add(Criteria.where("traits").in(trait));
        }

        if (!criteriaList.isEmpty()) {
            query.addCriteria(new Criteria().andOperator(criteriaList.toArray(new Criteria[0])));
        }

        long total = mongoTemplate.count(query, ProductDocument.class);

        query.with(pageable);

        List<ProductDocument> documents = mongoTemplate.find(query, ProductDocument.class);

        List<ProductSimpleDto> dtos = documents.stream()
                .map(productMapper::toSimpleDto)
                .collect(Collectors.toList());

        return new PageImpl<>(dtos, pageable, total);
    }

    public ProductDto getProductDetail(String id) {
        ProductDocument productDocument = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return productMapper.toProductDto(productDocument);
    }

    public List<String> getAllGroups() {
        return mongoTemplate.query(ProductDocument.class)
                .distinct("group")
                .as(String.class)
                .all();
    }

    public List<String> getTraitsByGroup(String group) {
        Query query = new Query();

        if(group != null && !group.isEmpty()) {
            query.addCriteria(Criteria.where("group").is(group));
        }

        List<ProductDocument> products = mongoTemplate.find(query, ProductDocument.class);

        return products.stream()
                .flatMap(product -> product.getTraits().stream())
                .distinct()
                .collect(Collectors.toList());
    }
}
