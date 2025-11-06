package br.com.fiap.resource;

import br.com.fiap.bo.AtendimentoBO;
import br.com.fiap.model.to.AtendimentoTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/mindev/atendimento")
public class AtendimentoResource {
    private AtendimentoBO atendimentoBO = new AtendimentoBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save(@Valid AtendimentoTO atendimento) {
        AtendimentoTO resultado = atendimentoBO.save(atendimento);
        if (resultado != null) {
            return Response.status(Response.Status.CREATED)
                    .entity(resultado)
                    .build();
        }
        return Response.status(Response.Status.BAD_REQUEST).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() {
        ArrayList<AtendimentoTO> resultado = atendimentoBO.findAll();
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
    public Response findByID(@PathParam("id") int idAtendimento) {
        AtendimentoTO resultado = atendimentoBO.findByID(idAtendimento);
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
    public Response delete(@PathParam("id") int idAtendimento){
        Response.ResponseBuilder response = null;
        if (atendimentoBO.delete(idAtendimento)) {
            response = Response.status(204); // 204 No Content
        } else {
            response = Response.status(404); //404 NOT FOUND
        }
        return response.build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@Valid AtendimentoTO atendimento, @PathParam("id") int idAtendimento){
        atendimento.setIdAtendimento(idAtendimento);
        AtendimentoTO resultado = atendimentoBO.update(atendimento);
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
