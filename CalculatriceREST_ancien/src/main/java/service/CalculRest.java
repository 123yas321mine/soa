package service;

import DAO.ResultatDAO;
import Model.Resultat;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

/** Les 4 opérations : chaque résultat est enregistré dans MySQL puis renvoyé en JSON. */
@Path("/calcul")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {

    private final Calculatrice calculService = new Calculatrice();
    private final ResultatDAO dao = new ResultatDAO();

    @GET
    @Path("/addition")
    public Response addition(@QueryParam("a") double a, @QueryParam("b") double b) {
        return enregistrer(a, b, "+", calculService.addition(a, b));
    }

    @GET
    @Path("/soustraction")
    public Response soustraction(@QueryParam("a") double a, @QueryParam("b") double b) {
        return enregistrer(a, b, "-", calculService.soustraction(a, b));
    }

    @GET
    @Path("/multiplication")
    public Response multiplication(@QueryParam("a") double a, @QueryParam("b") double b) {
        return enregistrer(a, b, "*", calculService.multiplication(a, b));
    }

    @GET
    @Path("/division")
    public Response division(@QueryParam("a") double a, @QueryParam("b") double b) {
        if (b == 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("erreur", "Division par zéro impossible"))
                    .build();
        }
        return enregistrer(a, b, "/", calculService.division(a, b));
    }

    private Response enregistrer(double a, double b, String operation, double valeur) {
        Resultat resultat = new Resultat(a, b, operation, valeur);
        dao.save(resultat);
        return Response.ok(resultat).build();
    }
}
