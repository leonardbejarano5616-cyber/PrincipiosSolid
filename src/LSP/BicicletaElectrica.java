package LSP;

public class BicicletaElectrica extends Vehiculo implements ConMotorElectrico{
    public BicicletaElectrica(String marca, int velocidadMax){
        super(marca, velocidadMax);
    }
    @Override 
    public void acelerar(){
        acelerarConMotorElectrico();
    }
    @Override 
    public void acelerarConMotorElectrico(){
        System.out.println(marca + " acelerando con Motor Electrico.");
    }
}
