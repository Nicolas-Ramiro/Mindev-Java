package br.com.fiap.resource;

import br.com.fiap.bo.AtendimentoPresencialBO;
import br.com.fiap.model.to.AtendimentoPresencialTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/mindev/presencial")
public class AtendimentoPresencialResource {
    private AtendimentoPresencialBO presencialBO = new AtendimentoPresencialBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save(@Valid AtendimentoPresencialTO presencial) {
        AtendimentoPresencialTO resultado = presencialBO.save(presencial);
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
        ArrayList<AtendimentoPresencialTO> resultado = presencialBO.findAll();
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
    public Response findByID(@PathParam("id") int idPresencial) {
        AtendimentoPresencialTO resultado = presencialBO.findByID(idPresencial);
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
    public Response delete(@PathParam("id") int idPresencial) {
        Response.ResponseBuilder response;
        if (presencialBO.delete(idPresencial)) {
            response = Response.status(204); // No Content
        } else {
            response = Response.status(404); // Not Found
        }
        return response.build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@Valid AtendimentoPresencialTO presencial, @PathParam("id") int idPresencial){
        presencial.setIdAtendimentoPre(idPresencial);
        AtendimentoPresencialTO resultado = presencialBO.update(presencial);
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
