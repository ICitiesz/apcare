/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Feedback;
import com.islandstudio.apcare.entity.domain.Payment;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.util.List;
import java.util.Objects;


public final class FeedbackPersistenceHandler extends BasePersistenceHandler<Feedback> {

    public FeedbackPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }


    public synchronized Feedback createFeedback(String comment,int rate, String paymentId ) {
        String feedbackId = AppContext.getContext().getIdCounterManager().getNextSequenceFeedbackId();

        Feedback feedback = new Feedback(
                feedbackId,
                comment,
                rate,
                paymentId,
                false
        );

        save(feedback, false);
        return feedback;
    }

    public synchronized Feedback getFeedbackByPaymentId(String paymentId) {
        return getAll().stream()
                .filter(feedback -> !feedback.isDeleted() && feedback.getPaymentID().equals(paymentId))
                .findFirst()
                .orElse(null);
    }

    @Override
    protected String getId(Feedback entity) {
        return entity.getFeedbackID();
    }

    @Override
    protected int getDataColumnLength() {
        return 5;
    }

    @Override
    protected Feedback fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        Feedback feedback = new Feedback(
                getValueFromString(dataRow[0]),
                getValueFromString(dataRow[1]),
                getValueFromString(dataRow[2], 0, Integer::parseInt),
                getValueFromString(dataRow[3]),
                getValueFromString(dataRow[4], false, Boolean::parseBoolean)
        );


        return feedback;
    }

    @Override
    protected String toDataRow(Feedback entity) {
        return constructDataRow(
                getValueAsString(entity.getFeedbackID()),
                getValueAsString(entity.getComment()),
                getValueAsString(entity.getRate()),
                getValueAsString(entity.getPaymentID()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Feedback entity) {

    }
}