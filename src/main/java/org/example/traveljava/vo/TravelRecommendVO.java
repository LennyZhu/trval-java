package org.example.traveljava.vo;

import lombok.Data;

import java.util.List;

@Data
public class TravelRecommendVO {
    private Boolean success;
    private String city;
    private Integer days;
    private Integer totalBudget;
    private List<DailyItinerary> dailyItinerary;
    private BudgetBreakdown budgetBreakdown;
    private List<String> tips;
    private List<String> warnings;
    private String error;
    private String rawResponse;

    @Data
    public static class DailyItinerary {
        private Integer day;
        private String date;
        private TimeSlot morning;
        private TimeSlot afternoon;
        private TimeSlot evening;
    }

    @Data
    public static class TimeSlot {
        private String spot;
        private String duration;
        private String ticket;
        private String transportation;
        private String description;
    }

    @Data
    public static class BudgetBreakdown {
        private Integer accommodation;
        private Integer food;
        private Integer transportation;
        private Integer tickets;
        private Integer other;
    }
}
