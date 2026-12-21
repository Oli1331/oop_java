package impl;

public class ParkingSpot {
    private int num;
    CarInformation carInf;
    private Status status;

    enum Status{
        FREE,
        FULL;
    }

    public ParkingSpot(int num,CarInformation carInf){
        this.carInf=carInf;
        this.num=num;
        status=Status.FREE;
    }

    public void toFill(){
        status = Status.FULL;
    }

    public void toFree(){
        status = Status.FREE;
    }

    public Status getStatus() {
        return status;
    }

    public Integer getNum() {
        return num;
    }
}
