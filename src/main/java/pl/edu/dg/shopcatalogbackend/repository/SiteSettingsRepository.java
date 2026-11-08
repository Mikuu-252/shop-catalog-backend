package pl.edu.dg.shopcatalogbackend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import pl.edu.dg.shopcatalogbackend.model.SiteSettingsDocument;

@Repository
public interface SiteSettingsRepository extends MongoRepository<SiteSettingsDocument, String> {
}
