package impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ParkingLot {
    List<ParkingSpot> parkingSpots;

    public ParkingLot(int count) {
        parkingSpots = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            parkingSpots.add(new ParkingSpot(i, new CarInformation(null,"","")));
        }
    }

    public boolean park(CarInformation car) {
        boolean flag = true;
        for (int i = 0; i + car.type().getSize() <= parkingSpots.size(); i++) {
            flag = true;
            for (int j = 0; j < car.type().getSize(); j++) {
                ParkingSpot currentSpot = parkingSpots.get(i + j);

                if (currentSpot.getStatus() == ParkingSpot.Status.FULL) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                for (int j = 0; j < car.type().getSize(); j++) {
                    ParkingSpot currentSpot = parkingSpots.get(i + j);
                    currentSpot.carInf = car;
                    currentSpot.toFill();
                }
                break;
            }
        }
        return flag;

    }


    public boolean leave(String carNumber) {
        int currentPointer = 0;
        boolean flag = false;
        while (currentPointer < parkingSpots.size()) {
            ParkingSpot currentSpot = parkingSpots.get(currentPointer);

            if (Objects.equals(currentSpot.carInf.number(), carNumber)) {
                currentSpot.toFree();
                flag = true;
            }
            currentPointer++;
        }
        return flag;
    }

    public void printStatus() {
        for (var el : parkingSpots) {
            System.out.print(el.getNum().toString() + ": " + el.getStatus());
            if (el.getStatus() == ParkingSpot.Status.FULL) {
                System.out.print(" --> " + el.carInf);
            }
            System.out.println();
        }
    }
}
