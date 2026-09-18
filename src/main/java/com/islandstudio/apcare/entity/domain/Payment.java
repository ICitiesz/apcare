/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.domain;


import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.persistence.SoftDeletable;
import java.time.LocalDateTime;

public class Payment implements SoftDeletable {
    private final String paymentId;
    private double consultantFee, labFee, medicalFee, totalAmount, discountAmount, finalAmount;
    private boolean isInsured;
    private PaymentStatus paymentStatus;
    private LocalDateTime date;
    private final String doctorId;
    private final String appointmentId;
    private boolean isDeleted;
    
   public Payment(String paymentId, double consultantFee, double labFee, double medicalFee, boolean isInsured,
                  double discountAmount, LocalDateTime date, PaymentStatus paymentStatus, String appointmentId,
                  String doctorId, boolean isDeleted) {
        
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
        this.isDeleted = isDeleted;
    }
    //get
    public String getPaymentId() { return paymentId; }
    public double getConsultantFee() { return consultantFee; }
    public double getLabFee() { return labFee; }
    public double getMedicalFee() { return medicalFee; }
    public double getTotalAmount() { return totalAmount; }
    public double getDiscountAmount() { return discountAmount; }
    public double getFinalAmount() { return finalAmount; }
    public boolean getIsInsured() { return isInsured; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public LocalDateTime getDate() { return date; }
    public String getDoctorId() { return doctorId; }
    public String getAppointmentId() { return appointmentId; }
    
    //set
    public void setConsultantFee(double consultantFee) {
        this.consultantFee = consultantFee;
        recalculateAmounts();
    }
    public void setLabFee(double labFee) {
        this.labFee = labFee;
        recalculateAmounts();
    }
    public void setMedicalFee(double medicalFee) {
        this.medicalFee = medicalFee;
        recalculateAmounts();
    }
    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
        recalculateAmounts();
    }
    public void setIsInsured(boolean isInsured) {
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
        return this.isDeleted;
    }
    
    @Override
    public void setDeleted(boolean deleted) {
        this.isDeleted = deleted;
    }
    
}
