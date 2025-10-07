import java.util.ArrayList;

public class InterfaceTest {

    public static void main(String[] args){

        Car oCar1 = new Car();
        // or...
        // is pointing to a variable type of motorvehicle
        MotorVehicle oCar2 = new Car();
        // but...
        // oCar1 can call method on Car, and oCar2 can't... see below:
        boolean b4Door;
        b4Door = oCar1.is4Door(); // Works because oCar1 is declared as car type
        // b4Door = oCar2.is4Door(); // Doesn't work because oCar2 is declared as Motorvehicle type

        // But... we can cast oCar2 into a car type specifically...
        if (oCar2 instanceof MotorVehicle){
            Car oCar3 = (Car)oCar2;
            // oCar3 and oCar2 are pointing to the exact same object
            b4Door = oCar3.is4Door();
            System.out.println("oCar3 is 4 door: " + b4Door);
        }

        Motorcycle oMotorcycle = new Motorcycle();
        ArrayList<Motorvehicle> lstVehicles = new ArrayList<>();
        lstVehicles.add(oCar1);
        lstVehicles.add(oCar2);
        lstVehicles.add(oMotorcycle);

        for (MotorVehicle oVehicle: lstVehicles){

            bolean bStarted = oVehicle.start();
            System.out.println("Vehicle Started: " + bStarted);

            if (oVehicle instanceof Car){
                System.out.println("This is a Car type.");
            }
        }
    }
}
