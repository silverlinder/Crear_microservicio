package com.empresa.customer.model;

import com.empresa.customer.valueObjetcs.CustomerEmail;
import com.empresa.customer.valueObjetcs.CustomerId;
import com.empresa.customer.valueObjetcs.CustomerName;

import java.time.Instant;

/*ENTIDAD*/
public class CustomerModel {
    /*tipos valueObjetc*/
    private final CustomerId id;
    private CustomerName name;
    private CustomerEmail email;
    private final Instant createdAt;

    /*constructor*/
    public CustomerModel(CustomerId id, CustomerName name ,CustomerEmail email, Instant createdAt) {
        /*Objects.requireNonNull()*/
        this.id = id;
        this.name = name;
        this.email = email;
        this.createdAt = createdAt;
    }

    /*getters*/
    public CustomerId getId() {return id;}
    public CustomerName getName() {return name;}
    public CustomerEmail getEmail(){return email;}

    public Instant getCreatedAt() {
        return createdAt;
    }

    /*setters reciben tipo valueObjets*/
    public void changeName (CustomerName nameNew){
        this.name = nameNew;
    }
    public void changeEmail (CustomerEmail emailNew){
        this.email = emailNew;
    }
    public static CustomerModel createNew(String rawName, String rawEmail) {
        return new CustomerModel(
                null, // El ID lo asignara el repositorio/ bbdd
                new CustomerName(rawName),
                new CustomerEmail(rawEmail),
                Instant.now()
        );
    }
}
