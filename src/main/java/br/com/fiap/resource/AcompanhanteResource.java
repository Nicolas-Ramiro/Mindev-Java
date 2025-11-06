package br.com.fiap.resource;

import br.com.fiap.bo.AcompanhanteBO;
import br.com.fiap.model.to.AcompanhanteTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/mindev/acompanhante")
public class AcompanhanteResource {
    private AcompanhanteBO acompanhanteBO = new AcompanhanteBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save(@Valid AcompanhanteTO acompanhante) {
        AcompanhanteTO resultado = acompanhanteBO.save(acompanhante);
        Response.ResponseBuilder response = null;
        if (resultado != null){
            response = Response.created(null);  // 201 - CREATED
        } else {
            response = Response.status(400);  // 401 - BAD REQUEST
        }
        response.entity(resultado);
        return response.build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() {
        ArrayList<AcompanhanteTO> resultado = acompanhanteBO.findAll();
        Response.ResponseBuilder response = null;
        if (resultado != null) {
            response = Response.ok(); // 200 - OK
        }
        else {
            response = Response.status(404);  // 404 - NOT FOUND
        }
        response.entity(resultado);
        return response.build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findByID(@PathParam("id") int idAcompanhante) {
        AcompanhanteTO resultado = acompanhanteBO.findByID(idAcompanhante);
        Response.ResponseBuilder response = null;
        if (resultado != null) {
            response = Response.ok();  // 200 (OK)
        } else {
            response = Response.status(404);  // 404 (NOT FOUND)
        }
        response.entity(resultado);
        return response.build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int idAcompanhante){
        Response.ResponseBuilder response = null;
        if (acompanhanteBO.delete(idAcompanhante)) {
            response = Response.status(204); // 204 No Content
        } else {
            response = Response.status(404); //404 NOT FOUND
        }
        return response.build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@Valid AcompanhanteTO acompanhante, @PathParam("id") int idAcompanhante){
        acompanhante.setIdAcompanhante(idAcompanhante);
        AcompanhanteTO resultado = acompanhanteBO.update(acompanhante);
        Response.ResponseBuilder response = null;
        if (resultado != null) {
            response = Response.created(null); // 201 - CREATED
        } else {
            response = Response.status(400); // 400 - BAD REQUEST
        }
        response.entity(resultado);
        return response.build();
    }
}
