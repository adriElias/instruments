package org.instruments;

import java.util.Arrays;

public class App
{
    public static void main( String[] args )
    {
        Instrument saxophone = new WindInstrument("Saxophone", 2000);
        Instrument violin = new StringInstrument("Violin", 1900);
        Instrument xylophone = new PercussionInstrument("Xylophone", 1800.50);

        System.out.println("------");
        saxophone.information();
        saxophone.play();

        System.out.println("------");
        violin.information();
        violin.play();

        System.out.println("------");
        xylophone.information();
        xylophone.play();

    }
}
