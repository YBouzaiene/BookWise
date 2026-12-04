package application;

import metier.BookingToken;

public class TestToken {
    public static void main(String[] args) {
        try {
            for (int i = 0; i < 8; i++) {
                BookingToken semaphore = new BookingToken();
                System.out.println("Token " + (i + 1) + " cree : " + semaphore.getNb());
            }
        } catch (RuntimeException e) {
            System.out.println("EXCEPTION : " + e.getMessage());
        }
    }
}