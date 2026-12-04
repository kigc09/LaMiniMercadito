package com.example.laminimercadito.domain;

import java.util.UUID;

public enum ItemType {
    ABARROTES, BEBIDAS, LACTEOS, BOTANAS, DULCES_Y_GOLOSINAS, PANADERIA  ;

    @Override
    public String toString(){
        return switch (this.ordinal()){
            case 0 -> "Abarrotes";
            case 1 -> "Bebidas";
            case 2 -> "Lacteos";
            case 3 -> "Botanas";
            case 4 -> "Dulces Y Golosinas";
            case 5 -> "Panaderia";
            default -> "Otra";
        };
    }
}
