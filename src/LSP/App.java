package LSP;

public class App {
    public static void main(String[] args){
        Vehiculo carro = new Carro("Chevrolet", 230);
        Vehiculo bicicleta = new Bicicleta("BMX", 25);
        Vehiculo bicicletaElectrica = new BicicletaElectrica("Lomar", 60);

        Vehiculo[] flota = {carro,bicicleta,bicicletaElectrica};

        for(Vehiculo v : flota){
            v.acelerar();
        }
    }
}