package SingleResponsability;

public class VehiculoReporsitorio {
    public void guardar(Vehiculo v){
        System.out.println("Conectano a la BD...");
        System.out.println("INSERT INTO vehiculos VALUES ('" + v.getMarca() + "'', " + v.getVelocidadMax() + ")");
    }
}
