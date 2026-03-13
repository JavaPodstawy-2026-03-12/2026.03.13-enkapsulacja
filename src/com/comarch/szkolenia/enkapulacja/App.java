package com.comarch.szkolenia.enkapulacja;

public class App {
    static void main() {
        Square square = new Square(5);

        System.out.println(square.getSide());
        System.out.println(square.getField());
        System.out.println(square.getCircle());

        square.setSide(6);

        System.out.println(square.getSide());
        System.out.println(square.getField());
        System.out.println(square.getCircle());

        square.setCircle(7);
        //

        square.setCircle(7);

        square.setCircle(7);

        square.setCircle(7);

        square.setCircle(7);

        square.setCircle(7);
    }
}
