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
            System.out.println("1. add Hotel\n2.getCheapestHotel\n3.change rates in exisiting hotels\n4.display Hotels");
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
                case 4:hotel.displayHotels();
                        break;
                default:check=false;
            }
        }
    }
}