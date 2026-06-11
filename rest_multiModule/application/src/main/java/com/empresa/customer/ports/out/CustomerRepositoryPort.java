package com.empresa.customer.ports.out;
/*INTERFACE CRUD -> se implementa persistence*/

import com.empresa.customer.model.CustomerModel;
import com.empresa.customer.valueObjetcs.CustomerEmail;
import com.empresa.customer.valueObjetcs.CustomerId;

import java.util.List;
import java.util.Optional;


public interface CustomerRepositoryPort {
    /*Create / Update*/
    CustomerModel save(CustomerModel customer);

    /*Buscar recibe valueObjetcs*/
    Optional<CustomerModel> getById(CustomerId id);
    Optional<CustomerModel> getByEmail(CustomerEmail email);

    /*Lista de clientes*/
    List<CustomerModel> getAll();

    /*Delete*/
    boolean delete(CustomerId id);

}
