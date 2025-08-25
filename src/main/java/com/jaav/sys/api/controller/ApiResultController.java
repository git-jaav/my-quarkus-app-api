package com.jaav.sys.api.controller;

import com.jaav.sys.api.service.ApiResultService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.MediaType;
import lombok.AllArgsConstructor;


@Path("/api-result")
//@AllArgsConstructor
@ApplicationScoped
public class ApiResultController {

    @Inject
    ApiResultService apiResultService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getApiResult() {
        //final var userId = UUID.fromString(securityContext.getUserPrincipal().getName());
        final var commentTest = "Esto  es una prueba =D";
        return Response.ok(apiResultService.getApiResult(commentTest))
                .status(Response.Status.OK).build();
    }

}
