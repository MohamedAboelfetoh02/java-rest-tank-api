package wsrest;

import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Path("tanks")
public class TankService {

    private static List<Tank> tanks = new ArrayList<>();

    static {
        tanks.add(new Tank("Leopard 1", "Germany", 105.0, 70, 65, 4));
        tanks.add(new Tank("T-34", "USSR", 76.2, 45, 55, 5));
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Tank> getTanks() {
        return tanks;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void addTank(Tank tank) {
        tanks.add(tank);
    }

    @PUT
    @Path("{name}")
    @Consumes(MediaType.APPLICATION_JSON)
    public void updateTank(@PathParam("name") String name, Tank updatedTank) {
        for (int i = 0; i < tanks.size(); i++) {
            if (tanks.get(i).name.equalsIgnoreCase(name)) {
                tanks.set(i, updatedTank);
                break;
            }
        }
    }

    @DELETE
    @Path("{name}")
    public void deleteTank(@PathParam("name") String name) {
        tanks.removeIf(t -> t.name.equalsIgnoreCase(name));
    }
}
