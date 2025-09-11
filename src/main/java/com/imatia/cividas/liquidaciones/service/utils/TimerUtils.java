package com.imatia.cividas.liquidaciones.service.utils;

public class TimerUtils {

    private Long initTime = 0L;
    private Long endTime = 0L;

    public TimerUtils() {
    }

    public Long getInitTime() {
        return initTime;
    }

    public void setInitTime() {
        this.initTime = System.nanoTime();
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime() {
        this.endTime = System.nanoTime();
    }

    public Long getDuration() {
        return endTime - initTime;
    }

    public Double getDurationInSeconds() {
        return getDuration() / 1000000000.0;
    }

    public String getDurationAsString() {
        double durationInSeconds = getDurationInSeconds();
        if (durationInSeconds > 60) {
            return getDurationInMinutessString();
        }
        return getDurationInSecondsString();
    }

    public String getDurationInSecondsString() {
        return String.format("%.3f", getDurationInSeconds()) + " segundos.";
    }

    public String getDurationInMinutessString() {
        long totalSeconds = Math.round(getDurationInSeconds());
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%d minutos y %d segundos.", minutes, seconds);
    }


}
