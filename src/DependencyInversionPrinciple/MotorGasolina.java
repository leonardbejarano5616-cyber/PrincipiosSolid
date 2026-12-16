package DependencyInversionPrinciple;

public class MotorGasolina implements Motor{
    @Override 
    public void encender(){
        System.out.println("El motor a gasolina encendidi.");
    }
}
