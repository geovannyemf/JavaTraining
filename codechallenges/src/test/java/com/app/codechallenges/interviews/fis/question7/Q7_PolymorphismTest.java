package com.app.codechallenges.interviews.fis.question7;

import com.app.codechallenges.interviews.fis.question7.Q7_Polymorphism.Car;
import com.app.codechallenges.interviews.fis.question7.Q7_Polymorphism.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Q7_PolymorphismTest {

    // Dynamic dispatch: Vehicle reference + Car object -> Car.start() runs
    @Test
    void vehicleRefCarObject_callsCarStart() {
        assertEquals("Car Started", Q7_Polymorphism.runDrive());
    }

    // Sanity: Vehicle object directly -> Vehicle.start() runs
    @Test
    void vehicleRefVehicleObject_callsVehicleStart() {
        Vehicle v = new Vehicle();
        assertEquals("Vehicle Started", v.start());
    }

    // Sanity: Car object directly -> Car.start() runs
    @Test
    void carRefCarObject_callsCarStart() {
        Car c = new Car();
        assertEquals("Car Started", c.start());
    }

    // The actual runtime type is Car, not Vehicle
    @Test
    void vehicleRefCarObject_instanceIsActuallyCar() {
        Vehicle v = new Car();
        assertInstanceOf(Car.class, v);
    }
}
