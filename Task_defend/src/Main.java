import impl.CarInformation;
import impl.ParkingLot;
import impl.TypeCar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        CarInformation carInformation = new CarInformation();
        ParkingLot parkingLot = new ParkingLot(10);
        parkingLot.park(new CarInformation(TypeCar.BIG_CAR,"123","Red"));
        parkingLot.park(new CarInformation(TypeCar.LIGHT_CAR,"111","Red"));
        parkingLot.park(new CarInformation(TypeCar.BIG_CAR,"222","Red"));

        parkingLot.printStatus();

        parkingLot.leave("111");
        parkingLot.leave("123");
        System.out.println("");

        parkingLot.printStatus();
        System.out.println("");

        parkingLot.park(new CarInformation(TypeCar.LIGHT_CAR,"111","Red"));
        parkingLot.park(new CarInformation(TypeCar.MOTOCYCLE,"321","Red"));

        parkingLot.printStatus();


    }
}
