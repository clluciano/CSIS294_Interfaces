// You can implement multiple interfaces but only extend one class
public class Car  implements MotorVehicle {

    // Reason for @Override: won't compile if interface DOESN'T have this method,
    // protecting programmer from misspelling, etc.
    @Override
    public boolean start(){
        return true;
    }

    @Override
    public boolean stop(){
        return false;
    }

    public boolean is4Door(){
        return true;
    }
}
