package com.dawan.atelier_implementation.interfaces.solution;

import com.dawan.atelier_implementation.interfaces.CalcInter;

public class Ma_Solution_nombre implements CalcInter {

    @Override
    public int mult(int a, int b) {
        return a * b;
    }

    @Override
    public int div(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro interdite");
        }
        return a / b; // division entière
    }
}
