package br.com.fiap.resource;

import br.com.fiap.bo.EncaminhamentoBO;
import br.com.fiap.model.to.EncaminhamentoTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/mindev/encaminhamento")
public class EncaminhamentoResource {
    private EncaminhamentoBO encaminhamentoBO = new EncaminhamentoBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save(@Valid EncaminhamentoTO encaminhamento) {
        EncaminhamentoTO resultado = encaminhamentoBO.save(encaminhamento);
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
        ArrayList<EncaminhamentoTO> resultado = encaminhamentoBO.findAll();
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
    public Response findByID(@PathParam("id") int idEncaminhamento) {
        EncaminhamentoTO resultado = encaminhamentoBO.findByID(idEncaminhamento);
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
    public Response delete(@PathParam("id") int idEncaminhamento){
        Response.ResponseBuilder response = null;
        if (encaminhamentoBO.delete(idEncaminhamento)) {
            response = Response.status(204); // 204 No Content
        } else {
            response = Response.status(404); //404 NOT FOUND
        }
        return response.build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@Valid EncaminhamentoTO encaminhamento, @PathParam("id") int idEncaminhamento){
        encaminhamento.setIdEncaminhamento(idEncaminhamento);
        EncaminhamentoTO resultado = encaminhamentoBO.update(encaminhamento);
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
