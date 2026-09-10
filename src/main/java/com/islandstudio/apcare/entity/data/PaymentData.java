package com.islandstudio.apcare.entity.data;

import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;

import java.time.LocalDateTime;
import java.util.Optional;

public final class PaymentData {
    private String paymentId;
    private double consultationFee;
    private double labFee;
    private double medicalFee;
    private double totalAmount;
    private boolean isInsured;
    private double discountAmount;
    private double finalAmount;
    private LocalDateTime paymentDate;
    private PaymentStatus paymentStatus;

    /* Foreign Key */
    private String appointmentId;
    private String doctorId;

    /* Foreign Object */
    private AppointmentData appointmentData;
    private DoctorData doctorData;

    public PaymentData(String paymentId, double consultationFee, double labFee, double medicalFee, double totalAmount, boolean isInsured, double discountAmount, double finalAmount, LocalDateTime paymentDate, PaymentStatus paymentStatus, String appointmentId, String doctorId) {
        this.paymentId = paymentId;
        this.consultationFee = consultationFee;
        this.labFee = labFee;
        this.medicalFee = medicalFee;
        this.totalAmount = totalAmount;
        this.isInsured = isInsured;
        this.discountAmount = discountAmount;
        this.finalAmount = finalAmount;
        this.paymentDate = paymentDate;
        this.paymentStatus = paymentStatus;
        this.appointmentId = appointmentId;
        this.doctorId = doctorId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public double getLabFee() {
        return labFee;
    }

    public void setLabFee(double labFee) {
        this.labFee = labFee;
    }

    public double getMedicalFee() {
        return medicalFee;
    }

    public void setMedicalFee(double medicalFee) {
        this.medicalFee = medicalFee;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public boolean isInsured() {
        return isInsured;
    }

    public void setInsured(boolean insured) {
        isInsured = insured;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public AppointmentData getAppointmentData() {
        return appointmentData;
    }

    public void setAppointmentData(AppointmentData appointmentData) {
        this.appointmentData = appointmentData;
    }

    public DoctorData getDoctorData() {
        return doctorData;
    }

    public void setDoctorData(DoctorData doctorData) {
        this.doctorData = doctorData;
    }

    public static final class DataEntityConfig extends BaseDataEntityConfiguration<PaymentData> {

        @Override
        public Optional<PaymentData> toDataEntity(String[] dataRow) {
            return Optional.empty();
        }

        @Override
        public String toDataRow(PaymentData dataEntity) {
            return "";
        }

        @Override
        public int getDataColumnLength() {
            return 0;
        }
    }
}
