package SingleResponsability;
public class App {
    public static void main(String[] args) throws Exception {
        Vehiculo carro = new Vehiculo("Chevrolet", 100);

        VehiculoReporsitorio repo = new VehiculoReporsitorio();
        repo.guardar(carro);

        VehiculoReporteGenerador reporte = new VehiculoReporteGenerador();
        reporte.generarPDF(carro);
    }
}
