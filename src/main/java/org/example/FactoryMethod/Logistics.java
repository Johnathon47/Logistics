package org.example.FactoryMethod;

public abstract class Logistics {
    protected abstract Transport createTransport();
    void planDelivery() {
        Transport t = createTransport();
    };
}
