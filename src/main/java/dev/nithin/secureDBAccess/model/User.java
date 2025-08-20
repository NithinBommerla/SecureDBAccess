package dev.nithin.secureDBAccess.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private String role;

    // Default constructor
    public User() {
    }

    // Full constructor
    public User(Long id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}

/*
spring.application.name=Secure DB Access Project
# Server configuration
server.port=8443
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=RomikaSouda
server.ssl.key-store-type=PKCS12
server.ssl.key-alias=tomcat

# Database configuration
spring.datasource.url=jdbc:mysql://localhost:3306/bookMyShowDB
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.show-sql = true
spring.jpa.show-sql = true
spring.jpa.open-in-view=false

# Security settings
spring.security.user.name=admin
spring.security.user.password=admin

# Session configuration
server.servlet.session.cookie.secure=true
server.servlet.session.cookie.http-only=true
*/