package com.islandstudio.apcare.entity.domain;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.core.AppContext;
import java.util.List;

// SoftDeletable had been interited (Parent class impelmented SoftDeletable)
/**
 *
 * @author USER
 */
public class MedicalManager extends User {
    private final String medicalManagerId;

    //Used to call satistics functions
    public MedicalManager(){
        this.medicalManagerId = null;
    }

    //Profile
    public MedicalManager(String userId, String fullName, String nationalId, Gender gender, String contactNum, String email, String password, Role role, boolean isActive, boolean isDeleted, String medicalManagerId) {
        super(userId, fullName, nationalId, gender, contactNum, email, password, role, isActive, isDeleted);
        this.medicalManagerId = medicalManagerId;
    }

    // Used for creating objects for non-user class
    public MedicalManager(String medicalManagerId, boolean isDeleted){
        super(isDeleted);
        this.medicalManagerId = medicalManagerId;

    }

    public MedicalManager(String userId, String medicalManagerId){
        super(userId);
        this.medicalManagerId = medicalManagerId;
    }
    
    // Text file structure
    public MedicalManager(String medicalManagerId, String userId, Boolean isDeleted){
        super(userId,isDeleted);
        this.medicalManagerId = medicalManagerId;
        this.isDeleted = isDeleted;
    }

    public MedicalManager(MedicalManager medicalManager, User user) {
        super(user);
        this.medicalManagerId = medicalManager.getMedicalManagerId();
        this.isDeleted = medicalManager.isDeleted();
    }
    
    // Construct relation between two objects in persistenceHandler
    public MedicalManager(MedicalManager medicalManager){
        super(medicalManager.getUserId());
        this.medicalManagerId = medicalManager.getMedicalManagerId();
    }

    // medical manager id is final cannot be setted
    public String getMedicalManagerId() {
        return medicalManagerId;
    }
    
    
    // static = the method belongs to the class not the object
    public static List<Payment> getAllPayments(int year){
        return AppContext.
                getContext().
                getPaymentPersistenceHandler().
                    getAll().
                    stream().
                    filter(p -> p.getDate().getYear() == year && p.isDeleted() == false).
                    toList();
    }
    
    public static List<Feedback> getAllFeedbacks(int year){
        List<Feedback> feedbacks =  AppContext.
                getContext().
                getFeedbackPersistenceHandler().
                getAll();
        for (Payment p : getAllPayments(year)){
            feedbacks.stream().filter(f -> f.getPaymentID().equals(p.getPaymentId()));
        }
        return feedbacks;
    }
    
    private static double calculateHCAHPS(int year){
        double total = 0;
        for(Feedback f : getAllFeedbacks(year)){
            total += f.getRate();
        }
        return total / (getAllFeedbacks(year).size() * 5) * 100;
    }
 
    private static double calculateNetCollectionRate(int year){
        List<Payment> allPayments = getAllPayments(year);
        double paidCount = 0;
        for (Payment p : allPayments){
            if(p.getPaymentStatus().equals(PaymentStatus.PAID)){
                paidCount += 1;
            }
        }

        return (paidCount/allPayments.size()) * 100;
    }
    
    private static String explainHCACPS(double score){
        if (score >= 80){
            return "Patients are very satisfied about our service";
        }else if (score >= 60){
            return "Patients are satisfied about our service";
        }else if (score >= 40){
            return "Patients are okay about our service";
        }else if (score >= 20){
            return "Patients are unsatisfied about our service";
        }else{
            return "Patients are very unsatisfied about our service";
        }
    }
    
    private static String explainNetCollectionRate(double rate){
        return "There are " + String.valueOf(100-rate) + "% payments haven't received";
    }
    
    public static String[] HCACPSDataRow(int year){
        String[] value = {"HCACPS", 
            String.valueOf(calculateHCAHPS(year) )+ '%',
            explainHCACPS(calculateHCAHPS(year))};
        return value;
    }
    
    public static String[] NetCollectionDataRow(int year){
        String[] value = {"Net Collection Rate", 
            String.valueOf(calculateNetCollectionRate(year)) + '%',
            explainNetCollectionRate(calculateNetCollectionRate(year))};
        return value;        
    }
    
}
