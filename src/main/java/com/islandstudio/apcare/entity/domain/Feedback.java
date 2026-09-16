package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.persistence.SoftDeletable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class Feedback implements SoftDeletable{
    private final String feedbackID;
    private String comment;
    private int rate;
    private final String paymentID;
    private boolean isDeleted;

    public Feedback(String feedbackID, String comment, int rate, String paymentID, boolean isDeleted) {
        this.feedbackID = feedbackID;
        this.comment = comment;
        this.paymentID = paymentID;
        this.rate = rate;
        this.isDeleted= isDeleted;
    }

    // Getters
    public String getFeedbackID() {
        return feedbackID;
    }

    public String getComment() {
        return comment;
    }

    public int getRate() {
        return rate;
    }

    public String getPaymentID() {
        return paymentID;
    }

    // Setters
    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setRate(int rate) {
        this.rate = rate;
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