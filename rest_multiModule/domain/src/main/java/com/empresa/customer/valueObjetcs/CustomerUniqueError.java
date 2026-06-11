package com.empresa.customer.valueObjetcs;
/*REGLA DE NEGOCIO : No puede existir otro cliente con el mismo email */
public class CustomerUniqueError {

    public void emailNotUsed (boolean emailExists){
        if(emailExists){
            throw new IllegalArgumentException("email already in use");
        }
    }
}
