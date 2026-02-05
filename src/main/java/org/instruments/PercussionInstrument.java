package org.instruments;

public class PercussionInstrument extends Instrument{
    public PercussionInstrument(String name, double price){
        super(name, price);
    }
    @Override
    public void play(){
        System.out.println("Percussion instrument playing");
    }
}
