package com.sinodal.demo.interfaces;

public interface Movable {
    boolean canMove(int fromRow, int fromCol, int toRow, int toCol);
    void move(int fromRow, int fromCol, int toRow, int toCol);
}
