/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Payment;
import com.islandstudio.apcare.result.PaymentResult;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public final class PaymentPersistenceHandler extends BasePersistenceHandler<Payment> {

    public PaymentPersistenceHandler(File persistenceFile) {
        super(persistenceFile);
    }

    public synchronized PaymentResult.CreatePaymentResult createPayment(double consultantFee, double labFee, double medicalFee,
                                                                        boolean isInsured, double discountAmount, LocalDateTime date,
                                                                        PaymentStatus paymentStatus, String appointmentId, String doctorId) {

        boolean isPaymentExistByAppointment = getAll().stream()
                .anyMatch(payment -> !payment.isDeleted() && payment.getAppointmentId().equals(appointmentId));

        if (isPaymentExistByAppointment) {
            return new PaymentResult.CreatePaymentResult.PaymentAlreadyExist("Payment already exists for the given appointment ID.");
        }

        String paymentId = AppContext.getContext().getIdCounterManager().getNextSequencePaymentId();

        Payment payment = new Payment(
                paymentId,
                consultantFee,
                labFee,
                medicalFee,
                isInsured,
                discountAmount,
                date,
                paymentStatus,
                appointmentId,
                doctorId,
                false
        );

        try {
            save(payment, false);
            return new PaymentResult.CreatePaymentResult.Success(payment);
        } catch (Exception e) {
            return new PaymentResult.CreatePaymentResult.Error("Error occurred while creating the payment.");
        }
    }

    public synchronized Payment updatePayment(Payment payment) {
        boolean isPaymentExist = getAll().stream()
                .anyMatch(existingPayment -> existingPayment.getPaymentId().equals(payment.getPaymentId()) && !existingPayment.isDeleted());

        if (!isPaymentExist) return null;

        try {
            save(payment, true);
            return payment;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public synchronized Payment getPaymentByAppointmentId(String appointmentId) {
        return getAll().stream()
                .filter(payment -> !payment.isDeleted() && payment.getAppointmentId().equals(appointmentId))
                .findFirst()
                .orElse(null);
    }

    public synchronized List<Payment> getPaymentsByDoctorId(String doctorId) {
        return getAll().stream()
                .filter(payment -> !payment.isDeleted() && payment.getDoctorId().equals(doctorId))
                .collect(Collectors.toList());
    }

    @Override
    protected String getId(Payment entity) {
        return entity.getPaymentId();
    }

    @Override
    protected int getDataColumnLength() {
        return 11;
    }

    @Override
    protected Payment fromDataRow(String[] dataRow) {
        if (!DataUtil.isValidDataColumnLength(dataRow, getDataColumnLength())) return null;

        return new Payment(
                getValueFromString(dataRow[0]),                             // paymentId (String)
                getValueFromString(dataRow[1], 0.0, Double::parseDouble),   // consultantFee (double)
                getValueFromString(dataRow[2], 0.0, Double::parseDouble),   // labFee (double)
                getValueFromString(dataRow[3], 0.0, Double::parseDouble),   // medicalFee (double)
                getValueFromString(dataRow[4], false, Boolean::parseBoolean),// isInsured (boolean)
                getValueFromString(dataRow[5], 0.0, Double::parseDouble),   // discountAmount (double)
                getValueFromString(dataRow[6], null, LocalDateTime::parse),  // date (LocalDateTime)
                getValueFromString(dataRow[7], null, PaymentStatus::fromString), // paymentStatus (PaymentStatus)
                getValueFromString(dataRow[8]),                             // appointmentId (String)
                getValueFromString(dataRow[9]),                             // doctorId (String)
                getValueFromString(dataRow[10], false, Boolean::parseBoolean)// isDeleted (boolean)
        );
    }

    @Override
    protected String toDataRow(Payment entity) {
        return constructDataRow(
                getValueAsString(entity.getPaymentId()),
                getValueAsString(entity.getConsultantFee()),
                getValueAsString(entity.getLabFee()),
                getValueAsString(entity.getMedicalFee()),
                getValueAsString(entity.getIsInsured()),
                getValueAsString(entity.getDiscountAmount()),
                getValueAsString(entity.getDate()),
                getValueAsString(entity.getPaymentStatus()),
                getValueAsString(entity.getAppointmentId()),
                getValueAsString(entity.getDoctorId()),
                getValueAsString(entity.isDeleted())
        );
    }

    @Override
    protected void validate(Payment entity) {

    }
}