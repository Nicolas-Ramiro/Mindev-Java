package br.com.fiap.resource;

import br.com.fiap.bo.MedicoBO;
import br.com.fiap.model.to.MedicoTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/mindev/medico")
public class MedicoResource {
    private MedicoBO medicoBO = new MedicoBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save(@Valid MedicoTO medico) {
        MedicoTO resultado = medicoBO.save(medico);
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
        ArrayList<MedicoTO> resultado = medicoBO.findAll();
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
    public Response findByID(@PathParam("id") int idMedico) {
        MedicoTO resultado = medicoBO.findByID(idMedico);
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
    public Response delete(@PathParam("id") int idMedico){
        Response.ResponseBuilder response = null;
        if (medicoBO.delete(idMedico)) {
            response = Response.status(204); // 204 No Content
        } else {
            response = Response.status(404); //404 NOT FOUND
        }
        return response.build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@Valid MedicoTO medico, @PathParam("id") int idMedico){
        medico.setIdMedico(idMedico);
        MedicoTO resultado = medicoBO.update(medico);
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
