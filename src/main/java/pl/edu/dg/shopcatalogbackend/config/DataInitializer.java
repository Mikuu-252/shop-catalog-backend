package pl.edu.dg.shopcatalogbackend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import pl.edu.dg.shopcatalogbackend.model.UserDocument;
import pl.edu.dg.shopcatalogbackend.repository.UserRepository;

import java.util.List;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                UserDocument admin = new UserDocument();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin"));
                admin.setRoles(List.of("ADMIN"));

                userRepository.save(admin);
            }
        };
    }
}
