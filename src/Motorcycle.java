public class Motorcycle implements MotorVehicle {

    @Override
    public boolean start(){
        return true;
    }

    @Override
    public boolean stop(){
        return false;
    }

    public boolean hasWindshield(){
        return true;
    }
}
