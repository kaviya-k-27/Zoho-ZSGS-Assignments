/*1. We want to store the information about different vehicles. Create a class named Vehicle with two data member named mileage and price. Create its two subclasses
---Car with data members to store ownership cost, warranty (by years), seating capacity and fuel type (diesel or petrol).
---Bike with data members to store the number of cylinders, number of gears, cooling type(air, liquid or oil), wheel type(alloys or spokes) and fuel tank size(in inches)
Make another two subclasses Audi and Ford of Car, each having a data member to store the model type.
Next, make two subclasses Bajaj and TVS, each having a data member to store the make-type.
Now, store and print the information of an Audi and a Ford car (i.e. model type, ownership cost,
 warranty, seating capacity, fuel type, mileage and price.) Do the same for a Bajaj and a TVS bike.*/


 class Vehicle {
    int mileage;
    int price;
}

class Car extends Vehicle {
    int ownershipCost;
    int warranty; // in years
    int seatingCapacity;
    String fuelType;
}

class Bike extends Vehicle {
    int numberOfCylinders;
    int numberOfGears;
    String coolingType;  // air, liquid or oil
    String wheelType;    // alloys or spokes
    int fuelTankSize;    // in inches
}

class Audi extends Car {
    String modelType;

    void display() {
        System.out.println("Model Type: " + modelType);
        System.out.println("Ownership Cost: " + ownershipCost);
        System.out.println("Warranty: " + warranty + " years");
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Mileage: " + mileage + " km/l");
        System.out.println("Price: Rs. " + price);
        System.out.println();
    }
}

class Ford extends Car {
    String modelType;

    void display() {
        System.out.println("Model Type: " + modelType);
        System.out.println("Ownership Cost: " + ownershipCost);
        System.out.println("Warranty: " + warranty + " years");
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Mileage: " + mileage + " km/l");
        System.out.println("Price: Rs. " + price);
        System.out.println();
    }
}

class Bajaj extends Bike {
    String makeType;

    void display() {
        System.out.println("Make Type: " + makeType);
        System.out.println("No. of Cylinders: " + numberOfCylinders);
        System.out.println("No. of Gears: " + numberOfGears);
        System.out.println("Cooling Type: " + coolingType);
        System.out.println("Wheel Type: " + wheelType);
        System.out.println("Fuel Tank Size: " + fuelTankSize + " inches");
        System.out.println("Mileage: " + mileage + " km/l");
        System.out.println("Price: Rs. " + price);
        System.out.println();
    }
}

class TVS extends Bike {
    String makeType;

    void display() {
        System.out.println("Make Type: " + makeType);
        System.out.println("No. of Cylinders: " + numberOfCylinders);
        System.out.println("No. of Gears: " + numberOfGears);
        System.out.println("Cooling Type: " + coolingType);
        System.out.println("Wheel Type: " + wheelType);
        System.out.println("Fuel Tank Size: " + fuelTankSize + " inches");
        System.out.println("Mileage: " + mileage + " km/l");
        System.out.println("Price: Rs. " + price);
        System.out.println();
    }
}

public class VehicleMain {
    public static void main(String[] args) {
        Audi audiCar = new Audi();
        audiCar.modelType = "Q7";
        audiCar.ownershipCost = 250000;
        audiCar.warranty = 4;
        audiCar.seatingCapacity = 5;
        audiCar.fuelType = "Diesel";
        audiCar.mileage = 15;
        audiCar.price = 7000000;

        Ford fordCar = new Ford();
        fordCar.modelType = "Mustang";
        fordCar.ownershipCost = 300000;
        fordCar.warranty = 3;
        fordCar.seatingCapacity = 4;
        fordCar.fuelType = "Petrol";
        fordCar.mileage = 12;
        fordCar.price = 5500000;

        Bajaj bajajBike = new Bajaj();
        bajajBike.makeType = "Pulsar";
        bajajBike.numberOfCylinders = 1;
        bajajBike.numberOfGears = 5;
        bajajBike.coolingType = "Air";
        bajajBike.wheelType = "Alloys";
        bajajBike.fuelTankSize = 13;
        bajajBike.mileage = 45;
        bajajBike.price = 125000;

        TVS tvsBike = new TVS();
        tvsBike.makeType = "Apache RTR";
        tvsBike.numberOfCylinders = 1;
        tvsBike.numberOfGears = 5;
        tvsBike.coolingType = "Oil";
        tvsBike.wheelType = "Spokes";
        tvsBike.fuelTankSize = 12;
        tvsBike.mileage = 50;
        tvsBike.price = 105000;

        System.out.println("----- Audi Car Details -----");
        audiCar.display();

        System.out.println("----- Ford Car Details -----");
        fordCar.display();

        System.out.println("----- Bajaj Bike Details -----");
        bajajBike.display();

        System.out.println("----- TVS Bike Details -----");
        tvsBike.display();
    }

}




