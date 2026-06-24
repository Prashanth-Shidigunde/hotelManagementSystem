package org.example.hotelManagement;

public class Hotel {
    private String hotelName;
    private int regularWeekDayRate;
    private int regularWeekendRate;
    private int rewardWeekDayRate;
    private int rewardWeekendRate;
    private int rating;

    public Hotel(String hotelName, int regularWeekDayRate, int regularWeekendRate   ) {
        this.hotelName = hotelName;
        this.regularWeekDayRate = regularWeekDayRate;
        this.regularWeekendRate = regularWeekendRate;
    }

    public Hotel(String hotelName, int rating, int regularWeekDayRate, int regularWeekendRate, int rewardWeekDayRate, int rewardWeekendRate) {
        this.hotelName = hotelName;
        this.regularWeekDayRate = regularWeekDayRate;
        this.regularWeekendRate = regularWeekendRate;
        this.rewardWeekDayRate = rewardWeekDayRate;
        this.rewardWeekendRate = rewardWeekendRate;
        this.rating = rating;
    }

    public int getRewardWeekDayRate() {
        return rewardWeekDayRate;
    }

    public void setRewardWeekDayRate(int rewardWeekDayRate) {
        this.rewardWeekDayRate = rewardWeekDayRate;
    }

    public int getRewardWeekendRate() {
        return rewardWeekendRate;
    }

    public void setRewardWeekendRate(int rewardWeekendRate) {
        this.rewardWeekendRate = rewardWeekendRate;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getRating() {
        return rating;
    }

    public void setRegularWeekDayRate(int regularWeekDayRate) {
        this.regularWeekDayRate = regularWeekDayRate;
    }

    public void setRegularWeekendRate(int regularWeekendRate) {
        this.regularWeekendRate = regularWeekendRate;
    }

    public int getRegularWeekDayRate() {
        return regularWeekDayRate;
    }

    public String getHotelName() {
        return hotelName;
    }

    public int getRegularWeekendRate() {
        return regularWeekendRate;
    }

    @Override
    public String toString() {
        return "HotelName : "+hotelName+"\nRegularWeekDayRate : "+regularWeekDayRate+"\nRegularWeekDayRate"+regularWeekendRate;
    }
}
