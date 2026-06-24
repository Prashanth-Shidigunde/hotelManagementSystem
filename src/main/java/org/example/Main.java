package org.example;

import org.example.hotelManagement.HotelManage;
import org.example.hotelManagement.HotelReservationException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Hotel Reservation Program");

        Scanner sc = new Scanner(System.in);
        HotelManage hotel = new HotelManage();

        boolean check = true;

        while (check) {

            System.out.println("\n========== HOTEL RESERVATION ==========");
            System.out.println("1. Add Hotel");
            System.out.println("2. Find Cheapest Hotel");
            System.out.println("3. Update Weekday & Weekend Rates");
            System.out.println("4. Add Rating");
            System.out.println("5. Find Top Rated Hotel");
            System.out.println("6. Add Reward Rates");
            System.out.println("7. Cheapest Best Rated Hotel");
            System.out.println("8. Cheapest Best Rated Hotel Using Streams (Reward)");
            System.out.println("9. Cheapest Best Rated Hotel Using Streams (Regular)");
            System.out.println("10. Display Hotels");
            System.out.println("0. Exit");

            int select = sc.nextInt();
            sc.nextLine();

            try {

                switch (select) {

                    case 1:

                        hotel.addHotel();
                        break;

                    case 2:

                        System.out.println("Enter dates (yyyyMMdd)");
                        System.out.print("Date 1 : ");
                        String d1 = sc.nextLine();

                        System.out.print("Date 2 : ");
                        String d2 = sc.nextLine();

                        System.out.print("Date 3 : ");
                        String d3 = sc.nextLine();

                        System.out.println(
                                hotel.cheapestHotel(d1, d2, d3));
                        break;

                    case 3:

                        System.out.print("Hotel Name : ");
                        String hotelName = sc.nextLine();

                        System.out.print("Weekday Rate : ");
                        int weekdayRate = sc.nextInt();

                        System.out.print("Weekend Rate : ");
                        int weekendRate = sc.nextInt();

                        System.out.println(
                                hotel.addWeekendAndWeekdaysRate(
                                        hotelName,
                                        weekdayRate,
                                        weekendRate));
                        break;

                    case 4:

                        System.out.print("Hotel Name : ");
                        hotelName = sc.nextLine();

                        System.out.print("Rating : ");
                        int rating = sc.nextInt();

                        System.out.println(
                                hotel.addRatings(
                                        hotelName,
                                        rating));
                        break;

                    case 5:

                        System.out.print("Date 1 : ");
                        d1 = sc.nextLine();

                        System.out.print("Date 2 : ");
                        d2 = sc.nextLine();

                        System.out.print("Date 3 : ");
                        d3 = sc.nextLine();

                        System.out.println(
                                hotel.topRatedHotel(
                                        d1,
                                        d2,
                                        d3));
                        break;

                    case 6:

                        System.out.print("Hotel Name : ");
                        hotelName = sc.nextLine();

                        System.out.print("Reward Weekday Rate : ");
                        int rewardWeekday = sc.nextInt();

                        System.out.print("Reward Weekend Rate : ");
                        int rewardWeekend = sc.nextInt();

                        System.out.println(
                                hotel.addRewardRates(
                                        hotelName,
                                        rewardWeekday,
                                        rewardWeekend));
                        break;

                    case 7:

                        System.out.print("Customer Type (REGULAR/REWARD): ");
                        String customerType = sc.nextLine();

                        System.out.print("Date 1 : ");
                        d1 = sc.nextLine();

                        System.out.print("Date 2 : ");
                        d2 = sc.nextLine();

                        System.out.println(
                                hotel.cheapestBestRatedHotel(
                                        customerType,
                                        d1,
                                        d2));
                        break;

                    case 8:

                        System.out.print("Date 1 : ");
                        d1 = sc.nextLine();

                        System.out.print("Date 2 : ");
                        d2 = sc.nextLine();

                        System.out.println(
                                hotel.cheapestBestRatedHotelUsingStreams(
                                        "REWARD",
                                        d1,
                                        d2));
                        break;

                    case 9:

                        System.out.print("Date 1 : ");
                        d1 = sc.nextLine();

                        System.out.print("Date 2 : ");
                        d2 = sc.nextLine();

                        System.out.println(
                                hotel.cheapestBestRatedHotelForRegularCustomerUsingStreams(
                                        d1,
                                        d2));
                        break;

                    case 10:

                        hotel.displayHotels();
                        break;

                    case 0:

                        check = false;
                        System.out.println("Thank You");
                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } catch (HotelReservationException e) {

                System.out.println(
                        "Exception : " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Error : " + e.getMessage());
            }
        }

        sc.close();
    }
}