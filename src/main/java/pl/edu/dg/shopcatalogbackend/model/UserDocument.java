package pl.edu.dg.shopcatalogbackend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "users")
@Data
public class UserDocument {
    @Id
    private String id;

    private String username;
    private String password;
    private List<String> roles;
}
