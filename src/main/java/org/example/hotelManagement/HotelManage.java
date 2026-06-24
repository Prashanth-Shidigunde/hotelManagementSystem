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
    public String cheapestHotel(String... days){
        ArrayList<String> dayList=new ArrayList<>(Arrays.asList(days));
        Hotel minHotel=null;
        int minCost=Integer.MAX_VALUE;
        for(Hotel hotel:hotels){
            int totalAmount=0;
            for(String day:dayList){
                DateTimeFormatter dateInput = DateTimeFormatter.ofPattern("yyyyMMdd");
                LocalDate date = LocalDate.parse(day, dateInput);
                DayOfWeek dayOfWeek=date.getDayOfWeek();
                if(dayOfWeek==DayOfWeek.SATURDAY || dayOfWeek==DayOfWeek.SUNDAY){
                    totalAmount+=hotel.getRegularWeekendRate();
                }
                else{
                    totalAmount+=hotel.getRegularWeekDayRate();
                }
            }
            if(totalAmount<minCost){
                minCost=totalAmount;
                minHotel=hotel;
            }

        }
        if(minHotel==null){
            System.out.println("No hotel addes");
        }
        return minHotel.getHotelName()+" "+minCost;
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
    //displayHotels
    public void displayHotels(){
        System.out.println("---------------------------");
        hotels.forEach(System.out::println);
        hotels.forEach(System.out::println);
        System.out.println("---------------------------");
    }
    public int hotelCount(){
        return hotels.size();
    }
}
