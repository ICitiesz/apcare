package com.islandstudio.apcare.constant;

import java.util.ArrayList;

public enum Job {
    EDUCATION,
    DOCUMENTATION,
    ROUNDING,
    SURGERY,
    EMERGENCIES,
    CONSULTATION;
        
    public static String formatValue(String value){
        return Character.toUpperCase(value.charAt(0)) + value.substring(1).toLowerCase();
    }
    
    public static String[] getAllJobs(){
        ArrayList<String> jobArray = new ArrayList();
        for (Job job:Job.values()){
            jobArray.add(formatValue(job.toString()));
        }
        return jobArray.toArray(String[]::new);
    }
}

