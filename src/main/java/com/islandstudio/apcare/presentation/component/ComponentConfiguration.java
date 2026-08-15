package com.islandstudio.apcare.presentation.component;

public interface ComponentConfiguration {
    /**
     * A function that configure custom component without interfering
     * with the `initComponents` as the `initComponents` will be overwritten
     * by the Netbeans code generation. This function should be use after the
     * `initComponents` function
     */
    void configureCustomComponent();
}
