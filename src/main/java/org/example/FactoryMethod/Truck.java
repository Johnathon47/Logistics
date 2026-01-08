package org.example.FactoryMethod;

public class Truck implements Transport {
    @Override
    public void deliver() {
        System.out.println("Livrer par la route dans une boite. ");
    }
}
