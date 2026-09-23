package com.islandstudio.apcare.constant;

import java.util.ArrayList;

public enum Job {
    EDUCATION,
    DOCUMENTATION,
    ROUNDING,
    SURGERY,
    EMERGENCIES,
    CONSULTATION;
    
    
    @Override
    public String toString() {
        return Character.toUpperCase(this.name().charAt(0)) + this.name().substring(1).toLowerCase();
    }
    
    public static String[] getAllJobs(){
        ArrayList<String> jobArray = new ArrayList();
        for (Job job:(Job.values())){
            jobArray.add(job.toString());
        }
        return (String[]) jobArray.toArray(String[]::new);
    }
}

