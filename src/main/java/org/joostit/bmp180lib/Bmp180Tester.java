package org.joostit.bmp180lib;

import com.pi4j.io.i2c.I2CFactory;

public class Bmp180Tester {

    public static void main(String[] args) {

        Bmp180 sensor = null;
        try {
            sensor = new Bmp180();
        } catch (I2CFactory.UnsupportedBusNumberException e) {
            System.out.print(e.getMessage());
            e.printStackTrace();
        }

        if(sensor == null){
            System.out.println("Sensor == null");
            return;
        }


        try {
            System.out.println("Reading Pressure: ");
            sensor.readPressure();
        } catch (Exception e) {
            System.out.print(e.getMessage());
            e.printStackTrace();
        }

        try {
            System.out.println("Reading Temperature: ");
            sensor.readTemperature();
        } catch (Exception e) {
            System.out.print(e.getMessage());
            e.printStackTrace();
        }


    }

}
