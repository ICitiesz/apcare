package com.islandstudio.apcare.entity.domain;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import com.islandstudio.apcare.entity.BaseDomainEntityConfiguration;
import com.islandstudio.apcare.entity.data.FeedbackData;

public class Feedback {
    private final String feedbackID;
    private String comment;
    private int rate;
    private final String paymentID;

    public Feedback(String feedbackID, String comment, String paymentID, int rate) {
        this.feedbackID = feedbackID;
        this.comment = comment;
        this.paymentID = paymentID;
        this.rate = rate;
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

}