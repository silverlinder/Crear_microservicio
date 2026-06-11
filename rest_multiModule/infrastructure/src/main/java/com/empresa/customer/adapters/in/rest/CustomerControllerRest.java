package com.empresa.customer.adapters.in.rest;
/*Conectores a tecnologías */
/*Recibe un DTO de entrada, ejecuta un caso de uso y devuelve un Response con estado y cuerpo.*/
/*REST try/cat>
crea OBJ de Application (Services) con @Inject
usamos para de entradas y salidas clase RESPONSE Json->DTO y mapaeo DTO ->domain */

import com.empresa.customer.adapters.in.rest.dto.CreateCustomerRequests;
import com.empresa.customer.adapters.in.rest.dto.ErrorResponse;
import com.empresa.customer.adapters.in.rest.dto.ResponseCustomer;
import com.empresa.customer.model.CustomerModel;
import com.empresa.customer.ports.services.CustomerServices;


import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;

/* clases -> @Path @Produce @Consumes...
   endpoints -> @GET, @POST, @PUT, @DELETE..
   documentacion -> @Tag, @Operation, @APIResponse, @Parameter..*/

@Path("/customers")
@Consumes(MediaType.APPLICATION_JSON) /*recibe JSON*/
@Produces(MediaType.APPLICATION_JSON)/*envia JSON*/
@Tag(name = "Customers", description = "Operaciones relacionadas con clientes")
public class CustomerControllerRest {

    @Inject
    CustomerServices services; /*caseUse*/

    /* ----- CREAR -------*/

    @POST
    @Operation(summary = "create a customer")
    @APIResponse(responseCode = "201", description = "Customer created")
    public Response create(@RequestBody(description = "Datos para crear customer", required = true, content = @Content(schema = @Schema(implementation = CreateCustomerRequests.class)))
                               @Valid CreateCustomerRequests req){
        // ----------------------------
        // DEBUG: comprobar inyección y DTO
        // ----------------------------
        System.out.println(">> DEBUG services = " + services);
        System.out.println(">> DEBUG req = name=" + req.getName() + ", email=" + req.getEmail());

        try{
            /*Instanciamos CUSTOMER usando DTO y llamando al caso de uso -> desde esa capa guardará en repository*/
            CustomerModel created = services.executeCreate(req.getName(), req.getEmail());
            if (created == null) {
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity(new ErrorResponse("NULL_CUSTOMER", "services.executeCreate() devolvió null"))
                        .build();
            }
            /*devuelve STATUS de Response->Estado, Cuerpo ->Mapper(obj),y constructor*/
            return Response.status(Response.Status.CREATED)
                    .entity(toEntityMapper(created)) //salida JSON
                    .build();
        }
        catch(IllegalArgumentException e){
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse("VALIDATION_ERROR", e.getMessage()))
                    .build();
        }

    }

    /* ----- BUSCAR POR ID-------*/
    @GET
    @Path("/{id}")
    @Operation(summary = "Obtiene un cliente", description = "Recived a customer")
    @APIResponse(responseCode = "200", description = "Recived id customer")
    public Response getId(@PathParam("id") Long id){
        try {
            CustomerModel cliente = services.executeFind(id);
            /*redevuelve OK*/
            return Response.ok(toEntityMapper(cliente)).build();
        }
        catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse("NOT_FOUND", e.getMessage()))
                    .build();
        }
    }
    /*LISTAR*/
    @GET
    @Operation(summary = "Obtener todos los clientes",description = "Retorna la lista completa de clientes registrados")
    @APIResponse(responseCode = "200", description = "Lista de clientes")
    public Response list() {
        List<CustomerModel> all = services.executeList();

        List<ResponseCustomer> dtoList = all.stream()
                .map(this::toEntityMapper)
                .collect(Collectors.toList());

        return Response.ok(dtoList).build();
    }

    /*UPDATE CON ID*/
    @PUT
    @Path("/{id}")
    @Operation(summary = "Update an existing customer fully")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Customer updated"),
            @APIResponse(responseCode = "404", description = "Customer not found")
    })
    public Response update (@PathParam("id") Long id, CreateCustomerRequests req){
       try{
           CustomerModel updated = services.executeUpdate(id, req.getName(), req.getEmail());
           if (updated == null) {
               return Response.status(Response.Status.NOT_FOUND)
                       .entity(new ErrorResponse("NOT_FOUND", "Customer not found"))
                       .build();
           }
           return Response.ok(toEntityMapper(updated)).build();

       } catch (IllegalArgumentException e) {
           return Response.status(Response.Status.BAD_REQUEST)
                   .entity(new ErrorResponse("VALIDATION_ERROR", e.getMessage()))
                   .build();
       }
    }
    @PATCH
    @Path("/{id}")
    @Operation(summary = "Update customer email")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Customer updated"),
            @APIResponse(responseCode = "404", description = "Reminder not found")
    })
    public CustomerModel patchEmail(@PathParam("id") Long id, CreateCustomerRequests req){
        try{
            //code .....
        }catch(IllegalArgumentException e){

        }
        return null;
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete customer by ID")
    @APIResponses({
            @APIResponse(responseCode = "204", description = "Customer deleted"),
            @APIResponse(responseCode = "404", description = "Customer not found")
    })
    public Response delete(@PathParam("id") Long id) {
        try {
            boolean deleted = services.executeDelete(id);

            if (!deleted) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(new ErrorResponse("NOT_FOUND", "Customer not found"))
                        .build();
            }

            // 204 No Content es lo típico en DELETE correcto
            return Response.noContent().build();

        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse("INVALID_ID", "El id no es un UUID válido"))
                    .build();
        }
    }

    /*metodo Mapear Domain -> DTO salida (JSON) */
    private ResponseCustomer toEntityMapper(CustomerModel c) {
        if (c == null) {
            throw new IllegalStateException("CustomerModel is null. Check you code.");
        } //toString
        return new ResponseCustomer(
                c.getId().value().toString(),
                c.getName().value(),
                c.getEmail().value(),
                c.getCreatedAt().toString()
        );

    }


}
