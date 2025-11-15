/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.rest;

import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import mypack.entity.RoomClass;
import mypack.sessionbean.RoomClassFacadeLocal;

/**
 *
 * @author Windows
 */
@Path("/roomclasses")
public class RoomClassResource {
    @EJB
    private RoomClassFacadeLocal RoomClassFacade ;
    @GET
@Path("/list")
@Produces(MediaType.APPLICATION_JSON)
public List<RoomClass> getAll() {
    return RoomClassFacade.findAll();
}

@GET
@Path("/{id}")
@Produces(MediaType.APPLICATION_JSON)
public RoomClass getById(@PathParam("id") int id) {
    return RoomClassFacade.find(id);
}
    
}
