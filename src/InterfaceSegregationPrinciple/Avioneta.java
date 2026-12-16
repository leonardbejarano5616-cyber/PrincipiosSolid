package InterfaceSegregationPrinciple;

public class Avioneta implements Aereo, Terrestre{
    @Override 
    public void volar(){
        System.out.println("La Avioneta esta volando.");
    }
    @Override 
    public void andarEnTierra(){
        System.out.println("La Avioneta rueda por la tierra");
    }
}
