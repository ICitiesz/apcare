/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import java.util.Optional;

/**
 *
 * @author ganho
 */

public final class FeedbackData {
    private String feedbackId;
    private String comment;
    private int rate;

    /* Foreign Key */
    private String paymentId;

    /* Foreign Object */


    public FeedbackData(String feedbackId, int rate, String comment, String paymentId) {
        this.feedbackId = feedbackId;
        this.rate = rate;
        this.comment = comment;
        this.paymentId = paymentId;
    }

    // Getters
    public String getFeedbackID() { return feedbackId; }
    public int getRate() { return rate; }
    public String getComment() { return comment; }
    public String getPaymentID() { return paymentId; }

    // Setters
    public void setFeedbackID(String feedbackID) { this.feedbackId = feedbackID; }
    public void setRate(int rate) { this.rate = rate; }
    public void setComment(String comment) { this.comment = comment; }
    public void setPaymentID(String paymentID) { this.paymentId = paymentID; }

    public static final class DataEntityConfig extends BaseDataEntityConfiguration<FeedbackData> {

        @Override
        public Optional<FeedbackData> toDataEntity(String[] dataRow) {
            if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) {
                return Optional.empty();
            }

            FeedbackData feedbackData = new FeedbackData(
                    getValueFromString(dataRow[0]),
                    getValueFromString(dataRow[1], 0, (value) -> Integer.parseInt(value)), // rate 需转换为 int
                    getValueFromString(dataRow[2]),
                    getValueFromString(dataRow[3])
            );

            return Optional.of(feedbackData);
        }

        @Override
        public String toDataRow(FeedbackData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.feedbackId),
                    getValueAsString(dataEntity.rate),
                    getValueAsString(dataEntity.comment),
                    getValueAsString(dataEntity.paymentId)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 4;
        }
    }
}