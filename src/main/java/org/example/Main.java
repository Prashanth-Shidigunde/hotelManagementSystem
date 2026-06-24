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
            System.out.println("1. add Hotel\n2.display Hotels");
            int select = sc.nextInt();
            switch(select){
                case 1:hotel.addHotel();
                        break;
                case 2:hotel.displayHotels();
                        break;
                default:check=false;
            }
        }
    }
}