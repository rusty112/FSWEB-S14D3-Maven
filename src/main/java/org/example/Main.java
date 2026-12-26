package org.example;

import org.example.arge.CarSkeleton;
import org.example.arge.ElectricCar;
import org.example.arge.GasPoweredCar;
import org.example.arge.HybridCar;
import org.example.company.Car;
import org.example.company.Ford;
import org.example.company.Holden;
import org.example.company.Mitsubishi;

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
                new Car(8, "Base car"),
                new Mitsubishi(6, "Outlander VRX 4WD"),
                new Ford(6, "Ford Falcon"),
                new Holden(6, "Holden Commodore")
        };
        for (Car car : cars) {
            System.out.println(car.startEngine());
            System.out.println(car.accelerate());
            System.out.println(car.brake());
        }

        CarSkeleton[] skeletons = {
                new GasPoweredCar("Civic", "Benzinli sedan", 16.5, 4),
                new ElectricCar("Leaf", "Elektrikli hatchback", 270, 40),
                new HybridCar("Corolla", "Hibrit sedan", 24.2, 2, 4)
        };
        for (CarSkeleton car : skeletons) {
            printType(car);
            car.startEngine();
            car.drive();
        }
    }

    private static void printType(CarSkeleton car) {
        System.out.println(car.getName() + " -> " + car.getClass().getSimpleName());
    }
}
