/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.islandstudio.apcare.constant;

import java.util.ArrayList;

public enum Month {
    JANUARY,
    FEBRUARY,
    MARCH,
    APRIL,
    MAY,
    JUNE,
    JULY,
    AUGUST,
    SEPTEMBER,
    OCTOBER,
    NOVEMBER,
    DECEMBER;
    
    
    @Override
    public String toString() {
        return this.name().toLowerCase().transform((s -> s.replace(s.charAt(0), Character.toUpperCase(s.charAt(0)))));
    }
    
    public static String[] getAllMonths(){
        ArrayList monthArray = new ArrayList();
        for (Month month:(Month.values())){
            monthArray.add(month.toString());
        }
        return (String[]) monthArray.toArray(String[]::new);
    }
}
