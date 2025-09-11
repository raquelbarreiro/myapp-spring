package com.imatia.cividas.liquidaciones.service.liquidaciones;

import org.springframework.stereotype.Service;

import com.imatia.cividas.liquidaciones.model.SuccessfullNotificationForEmail;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DehuStatsService {

    private List<SuccessfullNotificationForEmail> successNotifications = new ArrayList<>();
    private Map<String, String> failedNotifications = new HashMap<>();
    private Map<String, String> failedCommunications = new HashMap<>();

    public DehuStatsService() {
    }

    public Map<String, String> getFailedNotifications() {
        return failedNotifications;
    }

    public void setFailedNotifications(Map<String, String> failedNotifications) {
        this.failedNotifications = failedNotifications;
    }


    public void addFailedNotifications(String notificationsId, String message) {
        failedNotifications.put(notificationsId, message);
    }
    
    public void addSuccessfullNotification(SuccessfullNotificationForEmail successfullNotificationForEmail) {
    	successNotifications.add(successfullNotificationForEmail);
    }

    public List<SuccessfullNotificationForEmail> getSuccessNotifications() {
        return successNotifications;
    }
    
    public Map<String, String> getFailedCommunications() {
        return failedCommunications;
    }

    public void setFailedCommunications(Map<String, String> failedCommunications) {
        this.failedCommunications = failedCommunications;
    }

    public void addFailedCommunications(String comunicationId, String message) {
        failedCommunications.put(comunicationId, message);
    }

    public void resetStats() {
        
    	successNotifications = new ArrayList<>();
        failedCommunications = new HashMap<>();
        failedNotifications = new HashMap<>();
    }
}
