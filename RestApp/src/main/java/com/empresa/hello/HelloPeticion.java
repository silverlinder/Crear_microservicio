package com.empresa.hello;

/*creamos recurso / peticion*/

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class HelloPeticion {
    /*tipo de metodo y salida*/
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hola(){
        return "Test 3: Hola peticion REST, usando Maven (dependencias y ciclo vida) + Microprofile (JAR-RS API) + OpenLiberty";
    }
}
