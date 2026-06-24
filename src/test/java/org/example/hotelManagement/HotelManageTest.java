package org.example.hotelManagement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HotelManageTest {
    @Test
    public void givenHotel_WhenAdded_ShouldIncreaseCount() {

        HotelManage system = new HotelManage();

        system.hotels.add(new Hotel("Lakewood", 110, 90));

        assertEquals(1, system.hotelCount());
    }
    @Test
    public void ReturnCheapestHotelByDate(){
        HotelManage system=new HotelManage();
        system.hotels.add(new Hotel("Lakewood", 110, 90));
        system.hotels.add(new Hotel("Bridgewood", 160, 60));
        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        String res= system.cheapestHotel("20260622","20260623","20260624");
        assertEquals("Lakewood 330",res);

    }
    @Test
    public void ReturnCheapestHotelByDate1(){
        HotelManage system=new HotelManage();
        system.hotels.add(new Hotel("Lakewood", 110, 90));
        system.hotels.add(new Hotel("Bridgewood", 160, 60));
        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        String res= system.cheapestHotel("20260621","20260622","20260623");
        assertEquals("Lakewood 310",res);

    }
    @Test
    public void ReturnWeekDayPRiceIf_change_Successfully(){
        HotelManage system=new HotelManage();
        system.hotels.add(new Hotel("Lakewood", 110, 90));
        system.addWeekendAndWeekdaysRate("Lakewood",150,110);
        assertEquals(150,system.hotels.getFirst().getRegularWeekDayRate());
    }
    @Test
    public void testWithweekendandweekdays(){
        HotelManage system=new HotelManage();
        system.hotels.add(new Hotel("Lakewood", 110, 90));
        system.hotels.add(new Hotel("Bridgewood", 160, 40));
        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        String res= system.cheapestHotel("20260626","20260627");
        assertEquals("Lakewood Bridgewood  200",res);

    }
    @Test
    public void testRatingsAddedSuccessfully(){
        HotelManage system=new HotelManage();
        system.hotels.add(new Hotel("Lakewood", 110, 90));
        system.hotels.add(new Hotel("Bridgewood", 160, 40));
        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        system.addRatings(3,4,5);
        assertEquals(4,system.hotels.get(1).getRating());
    }
    @Test
    public void testWithweekendandweekdays1(){
        HotelManage system=new HotelManage();
        system.hotels.add(new Hotel("Lakewood", 110, 90));
        system.hotels.add(new Hotel("Bridgewood", 160, 40));
        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        system.addRatings(3,4,5);
        String res= system.cheapestHotel1("20260626","20260627");
        assertEquals("Bridgewood 200",res);
    }
    @Test
    public void givenHotels_WhenFindingTopRatedHotel_ShouldReturnRidgewood() {

        HotelManage system = new HotelManage();

        system.hotels.add(new Hotel("Lakewood",  110, 90));

        system.hotels.add(new Hotel("Bridgewood",  160, 60));

        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        system.addRatings(3,4,5);
        String result = system.topRatedHotel("20260622", "20260623", "20260624");


        assertEquals("Ridgewood, Rating: 5 & Total Rates $660", result);
    }
}
