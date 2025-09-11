package com.imatia.cividas.liquidaciones.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NotificationExtraData {

    private Integer currentDocum;
    private Date currentDate;
    private Integer currentTramitNumber = 4;
    private List<String> idsAlfresco = new ArrayList<>();

    public NotificationExtraData() {
    }

    public Integer getCurrentDocum() {
        return currentDocum;
    }

    public void setCurrentDocum(Integer currentDocum) {
        this.currentDocum = currentDocum;
    }


    public Date getCurrentDate() {
        return currentDate;
    }

    public void setCurrentDate() {
        this.currentDate = new Date();
    }

    public void setCurrentDate(Date currentDate) {
        this.currentDate = currentDate;
    }

    public Integer getCurrentTramitNumber() {
        return currentTramitNumber;
    }

    public void setCurrentTramitNumber(Integer currentTramitNumber) {
        this.currentTramitNumber = currentTramitNumber;
    }

    public void resetCurrentTramitNumber() {
        this.currentTramitNumber = 4;
    }

    public void incrementCurrentTramitNumber() {
        this.currentTramitNumber = currentTramitNumber + 1;
    }

    public List<String> getIdsAlfresco() {
        return idsAlfresco;
    }

    public void setIdsAlfresco(List<String> idsAlfresco) {
        this.idsAlfresco = idsAlfresco;
    }
}
