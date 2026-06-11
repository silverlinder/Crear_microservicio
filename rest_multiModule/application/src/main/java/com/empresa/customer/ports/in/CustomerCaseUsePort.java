package com.empresa.customer.ports.in;
/*INTERFACE USE -> se implementa services*/

import com.empresa.customer.model.CustomerModel;

import java.util.List;

public interface CustomerCaseUsePort {

    CustomerModel executeCreate(String name, String email);

    CustomerModel executeFind(Long rawId);

    List<CustomerModel> executeList();

    CustomerModel executeUpdate(Long rawId, String name, String email);

    boolean executeDelete(Long rawId);


}
