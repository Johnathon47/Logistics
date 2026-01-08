package org.example.FactoryMethod;

public class Main {
    public static void main(String[] args) {
        Logistics roadLogistics = new RoadLogistics();

       roadLogistics.createTransport().deliver();

       Logistics seaLogisctics = new SeaLogistics();

       seaLogisctics.createTransport().deliver();
    }
}
