package pl.edu.dg.shopcatalogbackend.dto;

import lombok.Data;

@Data
public class JwtResponse {

    private final String token;
    private final String type = "Bearer";
    private final String username;

    public JwtResponse(String token, String username) {
        this.token = token;
        this.username = username;
    }

}
