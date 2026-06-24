package org.example;

import org.example.hotelManagement.HotelManage;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Welocome to Hotel Reservation Program");
        Scanner sc=new Scanner(System.in);
        HotelManage hotel=new HotelManage();
        boolean check=true;
        while(check){
            System.out.println("1. add Hotel\n2.getCheapestHotel\n3.change rates in exisiting hotels\n4. add rating to hotel\n5.Find TOp RatedHotels\n6.display Hotels");
            int select = sc.nextInt();
            switch(select){
                case 1:hotel.addHotel();
                        break;
                case 2:System.out.println("enter three days in yyyymmdd formate");
//                        String day1=sc.nextLine();
//                        String day2=sc.nextLine();
//                        String day3=sc.nextLine();
                        System.out.println("MinHotel is="+hotel.cheapestHotel("20260622","20260623","20260624"));
                        break;
                case 3:System.out.println("Enter hotelName and weekday and weekendRate");
                       System.out.println(hotel.addWeekendAndWeekdaysRate("Lakewood",110,90));
                       break;
                case 4:
                        System.out.println("Enter hotel name and rating");
                        String hotelName=sc.nextLine();
                        int rating=sc.nextInt();
                        System.out.println("added successfully"+hotel.addRatings(hotelName,rating));
                        break;
                case 5:System.out.println("enter three days in yyyymmdd formate");
//                        String day1=sc.nextLine();
//                        String day2=sc.nextLine();
//                        String day3=sc.nextLine();
                        System.out.println("TopRatedHotel  is="+hotel.topRatedHotel("20260622","20260623","20260624"));
                    break;
                case 6:hotel.displayHotels();
                        break;
                default:check=false;
            }
        }
    }
}