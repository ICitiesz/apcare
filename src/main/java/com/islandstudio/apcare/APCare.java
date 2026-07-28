package com.islandstudio.apcare;

public class APCare {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        System.out.println(new APCare().getGreeting());
    }
}
