package br.com.fiap.resource;

import br.com.fiap.bo.TeleatendimentoBO;
import br.com.fiap.model.to.AtendimentoTO;
import br.com.fiap.model.to.TeleatendimentoTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/mindev/teleatendimento")
public class TeleatendimentoResource {

    private TeleatendimentoBO teleBO = new TeleatendimentoBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save(@Valid TeleatendimentoTO tele) {
        TeleatendimentoTO resultado = teleBO.save(tele);
        Response.ResponseBuilder response;
        if (resultado != null) {
            response = Response.created(null); // 201 CREATED
        } else {
            response = Response.status(400);   // 400 BAD REQUEST
        }
        response.entity(resultado);
        return response.build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() {
        ArrayList<TeleatendimentoTO> resultado = teleBO.findAll();
        Response.ResponseBuilder response;
        if (resultado != null && !resultado.isEmpty()) {
            response = Response.ok();
        } else {
            response = Response.status(404);
        }
        response.entity(resultado);
        return response.build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findByID(@PathParam("id") int idTeleatendimento) {
        TeleatendimentoTO resultado = teleBO.findByID(idTeleatendimento);
        Response.ResponseBuilder response;
        if (resultado != null) {
            response = Response.ok();
        } else {
            response = Response.status(404);
        }
        response.entity(resultado);
        return response.build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int idTeleatendimento) {
        Response.ResponseBuilder response;
        if (teleBO.delete(idTeleatendimento)) {
            response = Response.status(204); // No Content
        } else {
            response = Response.status(404); // Not Found
        }
        return response.build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@Valid TeleatendimentoTO teleatendimento, @PathParam("id") int idTeleatendimento){
        teleatendimento.setIdTeleatendimento(idTeleatendimento);
        TeleatendimentoTO resultado = teleBO.update(teleatendimento);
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
