package com.empresa.customer.adapters.in.rest.dto;
/*DTO de respuesta -> serializa a JSON*/
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "ResponseCustomer", description = "Datos de salida de un cliente")
public class ResponseCustomer {
    //todos String
    private String id;
    private String name;
    private String email;
    private String createdAt;

    // Constructor vacío (importante para JSON-B)
    public ResponseCustomer() {
    }

    // Constructor completo (equivalente al record)
    public ResponseCustomer(String id, String name, String email, String createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.createdAt = createdAt;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    // Setters (recomendados para máxima compatibilidad con JSON-B)
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}