package org.example.FactoryMethod;

public class Ship implements Transport {
    @Override
    public  void deliver() {
        System.out.println("Livrer par la mer dans un conteneur.");
    }
}
