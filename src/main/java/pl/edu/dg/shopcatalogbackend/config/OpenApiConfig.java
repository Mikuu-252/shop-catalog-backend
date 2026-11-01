package pl.edu.dg.shopcatalogbackend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI subiektIntegrationOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Shop Catalog API")
                        .description("API for managing the shop catalog, including products, categories, and suppliers."
                        ));
    }
}