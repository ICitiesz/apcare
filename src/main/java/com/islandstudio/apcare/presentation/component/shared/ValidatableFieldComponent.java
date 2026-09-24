/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.ui.FlatRoundBorder;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

/**
 *
 * @author Aaron
 */
public abstract class ValidatableFieldComponent<T> extends javax.swing.JPanel implements ComponentConfiguration {
    private final LinkedHashMap<String, ValidationHintLabel> hints = new LinkedHashMap<>();
    protected final JPanel hintPanel;

    /**
     * Creates new form EnhancedTextField
     */

    public ValidatableFieldComponent() {
        initComponents();

        this.hintPanel = new JPanel();

        configureCustomComponent();
    }

    @Override
    public Dimension getPreferredSize() {
        return getLayout().preferredLayoutSize(this);
    }

    public abstract void setFieldValue(T value);

    public abstract T getFieldValue();

    public abstract boolean isFieldValid();

    protected boolean isHintEmpty() {
        return hints.isEmpty();
    }

    @Override
    public void configureCustomComponent() {
        BoxLayout boxLayout = new BoxLayout(hintPanel, BoxLayout.PAGE_AXIS);

        hintPanel.setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));
        hintPanel.setLayout(boxLayout);

        hintPanel.setOpaque(false);
        setOpaque(false);
    }

    protected JTextField createTextField(String placeHolderText, int width, int height) {
        JTextField textField = new JTextField();
        Dimension size = new Dimension(width, height);

        textField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeHolderText);
        textField.putClientProperty(FlatClientProperties.STYLE, "background: #0E0E52;");
        textField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");;
        textField.setFont(FontManager.getGoogleSansRegular().deriveFont(13f).deriveFont(Font.BOLD));
        textField.setForeground(ColorPalette.POWDER_SKY);
        textField.setPreferredSize(size);
        textField.setMinimumSize(size);
        textField.setMaximumSize(size);

        add(textField);
        add(hintPanel);

        return textField;
    }

    protected JPasswordField createPasswordField(String placeHolderText, int width, int height) {
        JPasswordField passwordField = new JPasswordField();
        Dimension size = new Dimension(width, height);

        passwordField.setBorder(new FlatRoundBorder());
        passwordField.putClientProperty(FlatClientProperties.STYLE, "showRevealButton: true");
        passwordField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeHolderText);
        passwordField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");;
        //passwordField.setBackground(new Color(14, 14, 82, 255));
        passwordField.setFont(FontManager.getGoogleSansRegular().deriveFont(13f).deriveFont(Font.BOLD));
        passwordField.setForeground(ColorPalette.POWDER_SKY);
        passwordField.setPreferredSize(size);
        passwordField.setMinimumSize(size);
        passwordField.setMaximumSize(size);

        add(passwordField);
        add(hintPanel);

        return passwordField;
    }

    protected JComboBox<T> createComboBoxField(int width, int height) {
        JComboBox<T> comboBoxField = new JComboBox<>();

        Dimension size = new Dimension(width, height);
        //comboBoxField.putClientProperty(FlatClientProperties.STYLE, "background: #0E0E52;");
        comboBoxField.putClientProperty(FlatClientProperties.STYLE, "background: #303030;");
        comboBoxField.setFont(FontManager.getGoogleSansRegular().deriveFont(13f).deriveFont(Font.BOLD));
        comboBoxField.setForeground(ColorPalette.POWDER_SKY);
        comboBoxField.setPreferredSize(size);
        comboBoxField.setMinimumSize(size);
        comboBoxField.setMaximumSize(size);

        add(comboBoxField);
        add(hintPanel);

        return comboBoxField;
    }

    protected JFormattedTextField createFormattedTextField(int width, int height) {
        JFormattedTextField jFormattedTextField = new JFormattedTextField();

        Dimension size = new Dimension(width, height);

        //jFormattedTextField.putClientProperty(FlatClientProperties.STYLE, "background: #0E0E52;");
        jFormattedTextField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");
        jFormattedTextField.setFont(FontManager.getGoogleSansRegular().deriveFont(13f).deriveFont(Font.BOLD));
        jFormattedTextField.setForeground(ColorPalette.POWDER_SKY);
        jFormattedTextField.setPreferredSize(size);
        jFormattedTextField.setMinimumSize(size);
        jFormattedTextField.setMaximumSize(size);

        add(jFormattedTextField);
        add(hintPanel);

        return jFormattedTextField;
    }

    protected void addHint(String validationHintType, String hintText) {
        if (hints.containsKey(validationHintType)) return;

        ValidationHintLabel validationHintLabel = new ValidationHintLabel(hintText, 200);

        hints.put(validationHintType, validationHintLabel);

        hintPanel.add(validationHintLabel);

        revalidate();
        repaint();
    }

    protected void removeHint(String validationHintType) {
        ValidationHintLabel removedHint = hints.remove(validationHintType);

        if (removedHint == null) return;

        hintPanel.remove(removedHint);

        revalidate();
        repaint();
    }

    protected void removeAllHint() {
        hints.forEach((_, value) -> {
            hintPanel.remove(value);
        });

        hints.clear();

        revalidate();
        repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setMaximumSize(new java.awt.Dimension(150, 40));
        setMinimumSize(new java.awt.Dimension(150, 40));
        setName(""); // NOI18N
        setPreferredSize(new java.awt.Dimension(150, 40));
        setRequestFocusEnabled(false);
        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.PAGE_AXIS));
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
