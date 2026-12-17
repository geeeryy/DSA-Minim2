package edu.upc.dsa.services;

import edu.upc.dsa.domain.to.VideoTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.apache.log4j.Logger;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio de vídeos de soporte (segundo mínimo). Ruta dummy: no hay base de datos,
 * devuelve unos vídeos fijos y escribe en la consola que se ha pedido la lista.
 */
@Api(value = "/media", description = "Vídeos de soporte")
@Path("/media")
public class MediaService {

    final static Logger logger = Logger.getLogger(MediaService.class);

    @GET
    @ApiOperation(value = "Consultar la lista de vídeos de soporte")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Vídeos de soporte", response = VideoTO.class, responseContainer = "List")
    })
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getVideos() {
        logger.info("GET /media: se pide la lista de videos de soporte");
        List<VideoTO> videos = new ArrayList<>();
        videos.add(new VideoTO("https://youtu.be/examrush-registro", "Este vídeo muestra cómo registrarse e iniciar sesión"));
        videos.add(new VideoTO("https://youtu.be/examrush-tienda", "Este vídeo muestra cómo comprar ventajas en la tienda"));
        videos.add(new VideoTO("https://youtu.be/examrush-nivel1", "Este vídeo muestra cómo pasar el primer nivel"));
        GenericEntity<List<VideoTO>> entity = new GenericEntity<List<VideoTO>>(videos) {};
        return Response.status(200).entity(entity).build();
    }
}
