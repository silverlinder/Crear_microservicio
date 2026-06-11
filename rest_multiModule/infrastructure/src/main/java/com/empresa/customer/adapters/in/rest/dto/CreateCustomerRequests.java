package com.empresa.customer.adapters.in.rest.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(name = "CreateCustomerRequests")
public class CreateCustomerRequests {

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotBlank(message = "email cannot be blank")
    @Email(message = "email format invalid")
    private String email;

    // Constructor por defecto (OBLIGATORIO para muchos deserializadores)
    public CreateCustomerRequests() {}

    public CreateCustomerRequests(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}