package impl;

public enum TypeCar {
    MOTOCYCLE(1),
    LIGHT_CAR(2),
    BIG_CAR(4);

    final int size;

    TypeCar(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }
}
