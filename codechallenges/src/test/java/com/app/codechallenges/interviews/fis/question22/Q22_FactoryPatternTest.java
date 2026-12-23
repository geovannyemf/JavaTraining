package com.app.codechallenges.interviews.fis.question22;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Q22_FactoryPatternTest {

    // --- Simple Factory ---
    @Test
    void simpleFactory_carro() {
        Vehiculo v = SimpleVehiculoFactory.crear("carro");
        assertEquals("carro", v.getTipo());
        assertEquals("Carro encendido", v.encender());
    }

    @Test
    void simpleFactory_moto() {
        Vehiculo v = SimpleVehiculoFactory.crear("moto");
        assertEquals("moto", v.getTipo());
    }

    @Test
    void simpleFactory_tipoDesconocido_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> SimpleVehiculoFactory.crear("avion"));
    }

    // --- Factory Method ---
    @Test
    void factoryMethod_carroCreator() {
        VehiculoCreator creator = new CarroCreator();
        assertEquals("Carro encendido", creator.entregar());
    }

    @Test
    void factoryMethod_motoCreator() {
        VehiculoCreator creator = new MotoCreator();
        assertEquals("Moto encendida", creator.entregar());
    }

    // --- Abstract Factory ---
    @Test
    void abstractFactory_carroFactory_creaFamiliaCompleta() {
        TransporteFactory factory = new CarroFactory();
        assertEquals("carro", factory.crearVehiculo().getTipo());
        assertEquals("seguro-auto", factory.crearSeguro().getTipo());
    }

    @Test
    void abstractFactory_motoFactory_creaFamiliaCompleta() {
        TransporteFactory factory = new MotoFactory();
        assertEquals("moto", factory.crearVehiculo().getTipo());
        assertEquals("seguro-moto", factory.crearSeguro().getTipo());
    }
}
