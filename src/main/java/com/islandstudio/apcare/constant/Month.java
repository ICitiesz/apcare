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
    
    public static String formatValue(String value){
        return Character.toUpperCase(value.charAt(0)) + value.substring(1).toLowerCase();
    }
    
    public static String[] getAllMonths(){
        ArrayList monthArray = new ArrayList();
        for (Month month:(Month.values())){
            monthArray.add(formatValue(month.toString()));
        }
        return (String[]) monthArray.toArray(String[]::new);
    }
}
