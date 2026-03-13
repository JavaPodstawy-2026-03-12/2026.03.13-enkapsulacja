package com.comarch.szkolenia.enkapulacja;

class Square {
    private int side;
    private int field;
    private int circle;

    public Square(int side) {
        this.side = side;
        this.field = side * side;
        this.circle = 4 * side;
    }

    public int getSide() {
        return side;
    }

    public int getField() {
        return field;
    }

    public int getCircle() {
        return circle;
    }

    public void setSide(int side) {
        this.side = side;
        this.field = side * side;
        this.circle = side * 4;
    }

    public void setCircle(int circle) {
        this.circle = circle;
        //dodatkowy kod
    }

    private void cos() {

    }
}
