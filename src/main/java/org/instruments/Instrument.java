package org.instruments;

public abstract class Instrument {
    protected String name;
    protected double price;

    static {
        System.out.println("--- We're in a static block ---");
    }

    {
        System.out.println("--- We're in a initialization block ---");
    }
    public Instrument(String name, double price){
        this.name = name;
        this.price = price;
        System.out.println("--- We're in a constructor ---");
    }

    public abstract void play();

    public void information(){
        System.out.println("Instrument: " + name + " Price: " + price);
    }
}
