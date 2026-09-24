/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.constant;

/**
 *
 * @author ganho
 */
public enum BloodType {
    A,
    B,
    AB,
    O,
    UNKNOWN;

    @Override
    public String toString() {
        if (this == UNKNOWN) {
            return "Unknown";
        }

        return this.name();
    }

    public static BloodType fromString(String bloodType) {
        if (bloodType == null || bloodType.isEmpty()) {
            return null;
        }

        try {
            return BloodType.valueOf(bloodType.toUpperCase().replace(' ', '_'));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
