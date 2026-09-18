package com.islandstudio.apcare.constant;

import java.util.ArrayList;

public enum Job {
    CONSULTATION,
    PRESCRIPTION,
    ACCESS_NEW_SYMPTOMS,
    SURGERY,
    HANDLE_EMERGENCIES;
    
    
    @Override
    public String toString() {
        return this.name().toLowerCase().transform((s -> s.replace(s.charAt(0), Character.toUpperCase(s.charAt(0)))));
    }
    
    public static String[] getAllJobs(){
        ArrayList<String> jobArray = new ArrayList();
        for (Job job:(Job.values())){
            jobArray.add(job.toString());
        }
        return (String[]) jobArray.toArray(String[]::new);
    }
}

