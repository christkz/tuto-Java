package Interface;

interface Vehicle {
    // all are the abstract methods.
    void start();

    void accelerate();

    void brake();
}

interface Bicycle {
    void start();

    void pedal();

    void accelerate();

    void brake();
}

class Car implements Vehicle, Bicycle {
    public void start() {
        System.out.println("Car started");
    }

    public void accelerate() {
        System.out.println("Car is accelerating");
    }

    public void brake() {
        System.out.println("Car has stopped");
    }

    public void pedal() {
        System.out.println("Bicycle is pedaling");
    }
}

class Main {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.start();
        myCar.accelerate();
        myCar.brake();
        myCar.pedal();
    }
}