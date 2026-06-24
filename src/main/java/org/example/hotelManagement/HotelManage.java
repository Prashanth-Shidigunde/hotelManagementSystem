package org.example.hotelManagement;

import java.util.ArrayList;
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
