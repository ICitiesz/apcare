/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.entity.data;

/**
 *
 * @author ganho
 */
import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;
import java.util.Optional;

public class FeedbackData {
    private String feedbackID;
    private int rate;
    private String comment;
    private String paymentID;


    public FeedbackData(String feedbackID, int rate, String comment, String paymentID) {
        this.feedbackID = feedbackID;
        this.rate = rate;
        this.comment = comment;
        this.paymentID = paymentID;
    }   

    // Getters
    public String getFeedbackID() { return feedbackID; }
    public int getRate() { return rate; }
    public String getComment() { return comment; }
    public String getPaymentID() { return paymentID; }

    // Setters
    public void setFeedbackID(String feedbackID) { this.feedbackID = feedbackID; }
    public void setRate(int rate) { this.rate = rate; }
    public void setComment(String comment) { this.comment = comment; }
    public void setPaymentID(String paymentID) { this.paymentID = paymentID; }


    public static final class DataEntityConfig extends BaseDataEntityConfiguration<FeedbackData> {
        
        @Override
        public Optional<FeedbackData> toDataEntity(String[] dataRow) {
            if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) {
                return Optional.empty();
            }

            FeedbackData feedbackData = new FeedbackData(
                    getValueFromString(dataRow[0]),
                    Integer.parseInt(dataRow[1].trim()), // rate 需转换为 int
                    getValueFromString(dataRow[2]),
                    getValueFromString(dataRow[3])
            );

            return Optional.of(feedbackData);
        }

        @Override
        public String toDataRow(FeedbackData dataEntity) {
            return constructDataRow(
                    getValueAsString(dataEntity.feedbackID),
                    getValueAsString(String.valueOf(dataEntity.rate)),
                    getValueAsString(dataEntity.comment),
                    getValueAsString(dataEntity.paymentID)
            );
        }

        @Override
        public int getDataColumnLength() {
            return 4;
        }
    }
}