/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;

/**
 *
 * @author ganho
 */
import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.persistence.SoftDeletable;
import java.time.LocalDateTime;

public class Payment implements SoftDeletable {
    private final String paymentId;
    private int consultantFee, labFee, medicalFee, totalAmount, discountAmount, finalAmount;
    private String isInsured;
    private PaymentStatus paymentStatus;
    private LocalDateTime date;
    private final String doctorId;
    private final String appointmentId;
    private boolean isDeleted;
    
   public Payment(String paymentId, String doctorId, String appointmentId, int consultantFee, int labFee, int medicalFee, 
                   int discountAmount, String isInsured, PaymentStatus paymentStatus, 
                   LocalDateTime date,
                   boolean isDeleted) {
        
        this.paymentId = paymentId;
        this.consultantFee = consultantFee;
        this.labFee = labFee;
        this.medicalFee = medicalFee;
        this.discountAmount = discountAmount;
        this.doctorId = doctorId;
        this.appointmentId = appointmentId;
        this.totalAmount = this.consultantFee + this.labFee + this.medicalFee;
        this.finalAmount = this.totalAmount - this.discountAmount;

        this.isInsured = isInsured;
        this.paymentStatus = paymentStatus;
        this.date = date;
        this.isDeleted=isDeleted;
    }
    //get
    public String getPaymentId() { return paymentId; }
    public int getConsultantFee() { return consultantFee; }
    public int getLabFee() { return labFee; }
    public int getMedicalFee() { return medicalFee; }
    public int getTotalAmount() { return totalAmount; }
    public int getDiscountAmount() { return discountAmount; }
    public int getFinalAmount() { return finalAmount; }
    public String getIsInsured() { return isInsured; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public LocalDateTime getDate() { return date; }
    
    //set
    public void setConsultantFee(int consultantFee) {
        this.consultantFee = consultantFee;
        recalculateAmounts();
    }
    public void setLabFee(int labFee) {
        this.labFee = labFee;
        recalculateAmounts();
    }
    public void setMedicalFee(int medicalFee) {
        this.medicalFee = medicalFee;
        recalculateAmounts();
    }
    public void setDiscountAmount(int discountAmount) {
        this.discountAmount = discountAmount;
        recalculateAmounts();
    }
    public void setIsInsured(String isInsured) {
        this.isInsured = isInsured;
    }
    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    private void recalculateAmounts() {
        this.totalAmount = this.consultantFee + this.labFee + this.medicalFee;
        this.finalAmount = this.totalAmount - this.discountAmount;
    }
    
    @Override
    public boolean isDeleted(){
        return false;
    }
    
    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }
    
}
