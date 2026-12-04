package application;

import metier.SlotCounter;

public class TestCounter {
    public static void main(String[] args) {
        SlotCounter c = new SlotCounter(10);
        c.incrementer(5);
        c.decrementer(3);
        try {
            c.decrementer(100);
        } catch (RuntimeException e) {
            System.out.println("EXCEPTION : " + e.getMessage());
        }
        System.out.println(c);
    }
}