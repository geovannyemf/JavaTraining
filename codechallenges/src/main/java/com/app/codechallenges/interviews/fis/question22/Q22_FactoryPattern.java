package com.app.codechallenges.interviews.fis.question22;

// ============================================================
// VARIANT 1: Simple Factory
// One static method with switch decides what to create.
// ============================================================
class SimpleVehiculoFactory {
    public static Vehiculo crear(String tipo) {
        switch (tipo) {
            case "carro": return new Carro();
            case "moto":  return new Moto();
            default: throw new IllegalArgumentException("tipo desconocido: " + tipo);
        }
    }
}

// ============================================================
// VARIANT 2: Factory Method
// Abstract class with abstract create(); each subclass decides.
// ============================================================
abstract class VehiculoCreator {
    public abstract Vehiculo crear();

    public String entregar() {
        Vehiculo v = crear();
        return v.encender();
    }
}

class CarroCreator extends VehiculoCreator {
    public Vehiculo crear() { return new Carro(); }
}

class MotoCreator extends VehiculoCreator {
    public Vehiculo crear() { return new Moto(); }
}

// ============================================================
// VARIANT 3: Abstract Factory
// Creates a family of related objects together.
// ============================================================
class SeguroAuto implements Seguro {
    public String getTipo() { return "seguro-auto"; }
}

class SeguroMoto implements Seguro {
    public String getTipo() { return "seguro-moto"; }
}

interface TransporteFactory {
    Vehiculo crearVehiculo();
    Seguro crearSeguro();
}

class CarroFactory implements TransporteFactory {
    public Vehiculo crearVehiculo() { return new Carro(); }
    public Seguro crearSeguro()    { return new SeguroAuto(); }
}

class MotoFactory implements TransporteFactory {
    public Vehiculo crearVehiculo() { return new Moto(); }
    public Seguro crearSeguro()    { return new SeguroMoto(); }
}

public class Q22_FactoryPattern {
    public static void main(String[] args) {
        // Simple Factory
        Vehiculo v1 = SimpleVehiculoFactory.crear("carro");
        System.out.println("Simple: " + v1.encender());

        // Factory Method
        VehiculoCreator creator = new MotoCreator();
        System.out.println("Factory Method: " + creator.entregar());

        // Abstract Factory
        TransporteFactory factory = new CarroFactory();
        System.out.println("Abstract: " + factory.crearVehiculo().encender() + " + " + factory.crearSeguro().getTipo());
    }
}
