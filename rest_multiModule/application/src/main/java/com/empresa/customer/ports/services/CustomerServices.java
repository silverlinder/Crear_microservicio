package com.empresa.customer.ports.services;
/*Injectamos Repository CRUD
- usamos CDI para ciclo de vida e inyectar dependencias */

import com.empresa.customer.model.CustomerModel;
import com.empresa.customer.ports.in.CustomerCaseUsePort;
import com.empresa.customer.ports.out.CustomerRepositoryPort;
import com.empresa.customer.valueObjetcs.CustomerEmail;
import com.empresa.customer.valueObjetcs.CustomerId;
import com.empresa.customer.valueObjetcs.CustomerName;
import com.empresa.customer.valueObjetcs.CustomerUniqueError;


import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.List;

@ApplicationScoped
public class CustomerServices implements CustomerCaseUsePort {

    /*instanciamos repositorio*/
    @Inject
    CustomerRepositoryPort repository;

    /*--------CREAMOS CLIENTE---------*/

    //comprobamos email unico
    private final CustomerUniqueError uniqueError = new CustomerUniqueError();
    boolean exists;

    // Metrics -> contamos cuántos clientes se han creado

    @Override
    public CustomerModel executeCreate(String name, String email){
        /*validamos*/
        CustomerEmail emailOk = new CustomerEmail(email);
        exists = repository.getByEmail(emailOk).isPresent();
        uniqueError.emailNotUsed(exists);

        /*instanciamos OBJ ->CREAMOS MODEL*/
        CustomerModel customer = CustomerModel.createNew(name, email);

        /*guardamos jpa*/
        CustomerModel saved = repository.save(customer);
        System.out.println(">> DEBUG Services saved=" + saved);

        return saved;
    }

    /*--------BUSCAR CLIENTE---------*/

    // Metrics -> tiempo que tarda en buscar

    @Override
    public CustomerModel executeFind(Long rawId) {
        CustomerId id = new CustomerId(rawId);
        return repository.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("customer not found"));
    }

    /*--------LISTAR CLIENTES---------*/
    @Override
    public List<CustomerModel> executeList() {
        return repository.getAll();
    }

    /*--------ACTUALIZAR CLIENTE---------*/
    @Override
    public CustomerModel executeUpdate(Long rawId, String name, String email){
        CustomerId idOk = new CustomerId(rawId);
        CustomerModel customer = repository.getById(idOk)
                .orElseThrow(() -> new IllegalArgumentException("customer not found"));
        /*metodos model que recibe ValueObjets*/
        if (name != null) customer.changeName(new CustomerName(name));
        if (email != null) customer.changeEmail(new CustomerEmail(email));

        return repository.save(customer);
    }

    /*--------ELIMINAR CLIENTE---------*/
    @Override
    public boolean executeDelete(Long rawId) {
        return repository.delete(new CustomerId(rawId));
    }

}
