package DependencyInversionPrinciple;

public class MotorElectrico implements Motor{
    @Override 
    public void encender(){
        System.out.println("Motor Electrico encendido en silencio.");
    }
}
