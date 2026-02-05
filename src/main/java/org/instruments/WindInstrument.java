package org.instruments;

public class WindInstrument extends Instrument{
    public WindInstrument(String name, double price){
        super(name, price);
    }

    @Override
    public void play() {
        System.out.println("Wind instrument playing.");
    }
}
