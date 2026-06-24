package org.example.hotelManagement;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class HotelManage {
    ArrayList<Hotel> hotels=new ArrayList<Hotel>();
    Scanner sc=new Scanner(System.in);

    //add hotel
    public void addHotel(){
        System.out.println("Enter Hotel Name");
        String name=sc.nextLine();
        System.out.println("Enter RegularCustomer for weekDays");
        int rate1=sc.nextInt();
        System.out.println("Enter RegularCustomer for weekendDays");
        int rate2=sc.nextInt();
        hotels.add(new Hotel(name,rate1,rate2));
        sc.nextLine();
        System.out.println("Succesfully add");
    }
    //find cheapest hotel
    public String cheapestHotel(String... days) {
        ArrayList<String> dayList = new ArrayList<>(Arrays.asList(days));
        int minCost = Integer.MAX_VALUE;
        ArrayList<Hotel> cheapestHotels= new ArrayList<Hotel>();
        for (Hotel hotel : hotels) {
            int totalAmount = 0;
            for (String day : dayList) {
                DateTimeFormatter dateInput = DateTimeFormatter.ofPattern("yyyyMMdd");
                LocalDate date = LocalDate.parse(day, dateInput);
                DayOfWeek dayOfWeek = date.getDayOfWeek();
                if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                    totalAmount += hotel.getRegularWeekendRate();
                } else {
                    totalAmount += hotel.getRegularWeekDayRate();
                }
            }
            if (totalAmount < minCost) {
                minCost = totalAmount;
                cheapestHotels.clear();
                cheapestHotels.add(hotel);
            }
            else if (totalAmount == minCost) {
                cheapestHotels.add(hotel);
            }

        }
        if (cheapestHotels.isEmpty()) {
            System.out.println("No hotel addes");
            return null;
        }
        String combine="";
        if(cheapestHotels.size()==1){
            return cheapestHotels.getFirst().getHotelName()+" "+minCost;
        }
        for(Hotel cheapest:cheapestHotels){
            combine+=cheapest.getHotelName()+" ";
        }
        return combine+ " " + minCost;
    }
    //UC6 based on rating if same hotels come
    public String cheapestHotel1(String... days) {
        ArrayList<String> dayList = new ArrayList<>(Arrays.asList(days));
        int minCost = Integer.MAX_VALUE;
        ArrayList<Hotel> cheapestHotels= new ArrayList<Hotel>();
        for (Hotel hotel : hotels) {
            int totalAmount = 0;
            for (String day : dayList) {
                DateTimeFormatter dateInput = DateTimeFormatter.ofPattern("yyyyMMdd");
                LocalDate date = LocalDate.parse(day, dateInput);
                DayOfWeek dayOfWeek = date.getDayOfWeek();
                if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
                    totalAmount += hotel.getRegularWeekendRate();
                } else {
                    totalAmount += hotel.getRegularWeekDayRate();
                }
            }
            if (totalAmount < minCost) {
                minCost = totalAmount;
                cheapestHotels.clear();
                cheapestHotels.add(hotel);
            }
            else if (totalAmount == minCost) {
                cheapestHotels.add(hotel);
            }

        }
        if (cheapestHotels.isEmpty()) {
            System.out.println("No hotel addes");
            return null;
        }
        if (cheapestHotels.size() == 1) {

            Hotel hotel = cheapestHotels.getFirst();

            return hotel.getHotelName()+" "+minCost;

        }

        Hotel bestRatedHotel = cheapestHotels.getFirst();

        for (Hotel hotel : cheapestHotels) {

            if (hotel.getRating() > bestRatedHotel.getRating()) {
                bestRatedHotel = hotel;
            }
        }
        return bestRatedHotel.getHotelName()+ " " + minCost;
    }

    //able to add weekend and weekdays rate
    public boolean addWeekendAndWeekdaysRate(String hotelName,
                                             int weekdayRate,
                                             int weekendRate) {

        for (Hotel hotel : hotels) {

            if (hotel.getHotelName().equalsIgnoreCase(hotelName)) {

                hotel.setRegularWeekDayRate(weekdayRate);
                hotel.setRegularWeekendRate(weekendRate);

                return true;
            }
        }

        return false;
    }
    //ability to add ratings to each hotel
    public boolean addRatings(String hotelName,int rating){
        for(Hotel hotel:hotels) {
            if (hotel.getHotelName().equalsIgnoreCase(hotelName)) {
                hotel.setRating(rating);
                return true;
            }
        }
        return false;
    }
    //UC7 ability find best rated Hotel Regardless Price
    public String topRatedHotel(String... days) {

        int topRate = Integer.MIN_VALUE;
        int bestCost = 0;

        ArrayList<Hotel> topRatedHotels = new ArrayList<>();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd");

        for (Hotel hotel : hotels) {

            int totalAmount = 0;

            for (String day : days) {

                LocalDate date =
                        LocalDate.parse(day, formatter);

                DayOfWeek dayOfWeek =
                        date.getDayOfWeek();

                if (dayOfWeek == DayOfWeek.SATURDAY ||
                        dayOfWeek == DayOfWeek.SUNDAY) {

                    totalAmount += hotel.getRegularWeekendRate();

                } else {

                    totalAmount += hotel.getRegularWeekDayRate();
                }
            }

            int rate = hotel.getRating();

            if (rate > topRate) {

                topRate = rate;
                bestCost = totalAmount;

                topRatedHotels.clear();
                topRatedHotels.add(hotel);

            } else if (rate == topRate) {

                topRatedHotels.add(hotel);
            }
        }

        if (topRatedHotels.isEmpty()) {
            return "No Hotels Available";
        }

        Hotel hotel = topRatedHotels.getFirst();

        return hotel.getHotelName()
                + ", Rating: "
                + hotel.getRating()
                + " & Total Rates $"
                + bestCost;
    }
    //UC9 ability to add reward rate
    public boolean addRewardRates(String hotelName,int rewardWeekDayRate,int rewardWeekendRate) {

        for (Hotel hotel : hotels) {

            if (hotel.getHotelName().equalsIgnoreCase(hotelName)) {

                hotel.setRewardWeekDayRate(rewardWeekDayRate);
                hotel.setRewardWeekendRate(rewardWeekendRate);
                return true;
            }
        }
        return false;
    }

    //displayHotels
    public void displayHotels(){
        System.out.println("---------------------------");
        hotels.forEach(System.out::println);
        hotels.forEach(System.out::println);
        System.out.println("---------------------------");
    }
    //Validate Customer
    public CustomerType validateCustomerType(
            String customerType)
            throws HotelReservationException {

        try {
            return CustomerType.valueOf(
                    customerType.toUpperCase());
        }
        catch (IllegalArgumentException e) {

            throw new HotelReservationException(
                    "Invalid Customer Type");
        }
    }
    //UC9 find best rated Hotel
    public String cheapestBestRatedHotel(
            String customerType,
            String... dates)
            throws HotelReservationException {

        CustomerType type =
                CustomerType.valueOf(
                        customerType.toUpperCase());

        Hotel bestHotel = null;

        int minCost = Integer.MAX_VALUE;

        for (Hotel hotel : hotels) {

            int totalCost = 0;

            for (String day : dates) {

                LocalDate date = validateDate(day);

                boolean weekend =
                        date.getDayOfWeek() ==
                                DayOfWeek.SATURDAY ||
                                date.getDayOfWeek() ==
                                        DayOfWeek.SUNDAY;

                if (type == CustomerType.REWARD) {

                    totalCost += weekend
                            ? hotel.getRewardWeekendRate()
                            : hotel.getRewardWeekDayRate();

                } else {

                    totalCost += weekend
                            ? hotel.getRegularWeekendRate()
                            : hotel.getRegularWeekDayRate();
                }
            }

            if (totalCost < minCost) {

                minCost = totalCost;
                bestHotel = hotel;

            } else if (totalCost == minCost &&
                    hotel.getRating() >
                            bestHotel.getRating()) {

                bestHotel = hotel;
            }
        }

        if (bestHotel == null) {
            return "No Hotels Available";
        }

        return bestHotel.getHotelName()
                + ", Rating: "
                + bestHotel.getRating()
                + " and Total Rates: $"
                + minCost;
    }
    //validate date
    private LocalDate validateDate(String date)
            throws HotelReservationException {

        try {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyyMMdd");

            return LocalDate.parse(date, formatter);

        } catch (Exception e) {

            throw new HotelReservationException(
                    "Date Format Not Supported");
        }
    }
    //UC11 using REGULAREXPRESSION jAVA8
    private void validateDateRegex(String date)
            throws HotelReservationException {

        if (!date.matches("\\d{8}")) {
            throw new HotelReservationException(
                    "Date Format Not Supported");
        }
    }
    //UC11 using java streams
    public String cheapestBestRatedHotelUsingStreams(
            String customerType,
            String... dates)
            throws HotelReservationException {

        validateCustomerType(customerType);

        Hotel bestHotel = hotels.stream()
                .min((h1, h2) -> {

                    int cost1 =
                            calculateRewardCost(h1, dates);

                    int cost2 =
                            calculateRewardCost(h2, dates);

                    if (cost1 != cost2) {
                        return Integer.compare(cost1, cost2);
                    }

                    return Integer.compare(
                            h2.getRating(),
                            h1.getRating());
                })
                .orElseThrow(() ->
                        new HotelReservationException(
                                "No Hotels Available"));

        int totalCost =
                calculateRewardCost(bestHotel, dates);

        return bestHotel.getHotelName()
                + ", Rating: "
                + bestHotel.getRating()
                + " and Total Rates: $"
                + totalCost;
    }
    //UC11 helper Method
    private int calculateRewardCost(
            Hotel hotel,
            String... dates) {

        int totalCost = 0;

        try {

            for (String day : dates) {

                LocalDate date =
                        validateDate(day);

                boolean weekend =
                        date.getDayOfWeek() ==
                                DayOfWeek.SATURDAY
                                ||
                                date.getDayOfWeek() ==
                                        DayOfWeek.SUNDAY;

                totalCost += weekend
                        ? hotel.getRewardWeekendRate()
                        : hotel.getRewardWeekDayRate();
            }

        } catch (HotelReservationException e) {

            throw new RuntimeException(e);
        }

        return totalCost;
    }
    //UC12 - cheapest best rated Hotel
    public String cheapestBestRatedHotelForRegularCustomerUsingStreams(
            String... dates)
            throws HotelReservationException {

        Hotel bestHotel = hotels.stream()
                .min((h1, h2) -> {

                    int cost1 =
                            calculateRegularCost(h1, dates);

                    int cost2 =
                            calculateRegularCost(h2, dates);

                    if (cost1 != cost2) {
                        return Integer.compare(cost1, cost2);
                    }

                    return Integer.compare(
                            h2.getRating(),
                            h1.getRating());
                })
                .orElseThrow(() ->
                        new HotelReservationException(
                                "No Hotels Available"));

        int totalCost =
                calculateRegularCost(bestHotel, dates);

        return bestHotel.getHotelName()
                + ", Rating: "
                + bestHotel.getRating()
                + " and Total Rates: $"
                + totalCost;
    }
    private int calculateRegularCost(
            Hotel hotel,
            String... dates) {

        int totalCost = 0;

        try {

            for (String day : dates) {

                LocalDate date = validateDate(day);

                boolean weekend =
                        date.getDayOfWeek() == DayOfWeek.SATURDAY ||
                                date.getDayOfWeek() == DayOfWeek.SUNDAY;

                totalCost += weekend
                        ? hotel.getRegularWeekendRate()
                        : hotel.getRegularWeekDayRate();
            }

        } catch (HotelReservationException e) {
            throw new RuntimeException(e);
        }

        return totalCost;
    }
    public int hotelCount(){
        return hotels.size();
    }
}
