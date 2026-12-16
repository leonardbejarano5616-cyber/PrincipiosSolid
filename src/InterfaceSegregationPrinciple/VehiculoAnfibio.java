package InterfaceSegregationPrinciple;

public class VehiculoAnfibio implements Terrestre, Acuatico{
    @Override 
    public void andarEnTierra(){
        System.out.println("El Vehiculo Anfibio anda por tierra.");
    }
    @Override 
    public void navegar(){
        System.out.println("El Vehiculo Anfibio esta flotando en el agua.");
    }
}