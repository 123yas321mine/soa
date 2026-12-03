package service;

import DAO.ResultatDAO;
import Model.Resultat;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

/** CRUD complet sur la table "resultats" : POST, GET, PUT, DELETE. */
@Path("/resultats")
@Produces(MediaType.APPLICATION_JSON)
public class ResultatRest {

    private final ResultatDAO dao = new ResultatDAO();

    // CREATE : POST /api/resultats/add
    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response add(Resultat r) {
        if (r == null) {
            return erreur(Response.Status.BAD_REQUEST, "Corps JSON attendu");
        }
        r.setId(null); // l'id est généré par MySQL
        dao.save(r);
        return Response.status(Response.Status.CREATED).entity(r).build();
    }

    // READ : GET /api/resultats/all
    @GET
    @Path("/all")
    public Response getAll() {
        return Response.ok(dao.findAll()).build();
    }

    // READ : GET /api/resultats/{id}
    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Resultat r = dao.findById(id);
        if (r == null) {
            return erreur(Response.Status.NOT_FOUND, "Résultat introuvable : " + id);
        }
        return Response.ok(r).build();
    }

    // UPDATE : PUT /api/resultats/update (le JSON doit contenir l'id)
    @PUT
    @Path("/update")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(Resultat r) {
        if (r == null || r.getId() == null) {
            return erreur(Response.Status.BAD_REQUEST, "Le JSON doit contenir l'id");
        }
        if (dao.findById(r.getId()) == null) {
            return erreur(Response.Status.NOT_FOUND, "Résultat introuvable : " + r.getId());
        }
        return Response.ok(dao.update(r)).build();
    }

    // DELETE : DELETE /api/resultats/{id}
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        if (dao.findById(id) == null) {
            return erreur(Response.Status.NOT_FOUND, "Résultat introuvable : " + id);
        }
        dao.delete(id);
        return Response.ok(Map.of("message", "Supprimé : " + id)).build();
    }

    private Response erreur(Response.Status statut, String message) {
        return Response.status(statut).entity(Map.of("erreur", message)).build();
    }
}
