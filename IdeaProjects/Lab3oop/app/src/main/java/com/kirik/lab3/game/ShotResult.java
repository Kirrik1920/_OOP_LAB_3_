package com.kirik.lab3.game;

public class ShotResult {

    public enum Type {
        HIT,
        MISS,
        DUPLICATE
    }

    private final int row;
    private final int column;
    private final Type type;

    public ShotResult(int row, int column, Type type) {
        this.row = row;
        this.column = column;
        this.type = type;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Type getType() {
        return type;
    }

    public boolean isHit() {
        return type == Type.HIT;
    }

    public boolean isMiss() {
        return type == Type.MISS;
    }

    public boolean isDuplicate() {
        return type == Type.DUPLICATE;
    }
}


