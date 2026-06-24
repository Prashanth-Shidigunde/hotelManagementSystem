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
        system.addRatings("Lakewood",3);
        system.addRatings("Bridgewood",4);
        system.addRatings("Ridgewood",5);
        assertEquals(4,system.hotels.get(1).getRating());
    }
    @Test
    public void testWithweekendandweekdays1(){
        HotelManage system=new HotelManage();
        system.hotels.add(new Hotel("Lakewood", 110, 90));
        system.hotels.add(new Hotel("Bridgewood", 160, 40));
        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        system.addRatings("Lakewood",3);
        system.addRatings("Bridgewood",4);
        system.addRatings("Ridgewood",5);
        String res= system.cheapestHotel1("20260626","20260627");
        assertEquals("Bridgewood 200",res);
    }
    @Test
    public void givenHotels_WhenFindingTopRatedHotel_ShouldReturnRidgewood() {

        HotelManage system = new HotelManage();

        system.hotels.add(new Hotel("Lakewood",  110, 90));

        system.hotels.add(new Hotel("Bridgewood",  160, 60));

        system.hotels.add(new Hotel("Ridgewood", 220, 150));
        system.addRatings("Lakewood",3);
        system.addRatings("Bridgewood",4);
        system.addRatings("Ridgewood",5);
        String result = system.topRatedHotel("20260622", "20260623", "20260624");


        assertEquals("Ridgewood, Rating: 5 & Total Rates $660", result);
    }
    @Test
    public void givenRewardRates_WhenAdded_ShouldReturnTrue() {

        HotelManage system = new HotelManage();

        system.hotels.add(new Hotel("Lakewood", 110, 90));

        boolean result =
                system.addRewardRates("Lakewood", 80, 80);

        assertTrue(result);

        Hotel hotel = system.hotels.getFirst();

        assertEquals(80, hotel.getRewardWeekDayRate());
        assertEquals(80, hotel.getRewardWeekendRate());
    }
    @Test
    public void givenRewardCustomer_WhenFindingCheapestBestRatedHotel_ShouldReturnRidgewood()
            throws HotelReservationException {

        HotelManage system = new HotelManage();

        system.hotels.add(
                new Hotel("Lakewood",110,90));

        system.hotels.add(
                new Hotel("Bridgewood",160,60));

        system.hotels.add(
                new Hotel("Ridgewood",220,150));

        system.addRatings("Lakewood",3);
        system.addRatings("Bridgewood",4);
        system.addRatings("Ridgewood",5);

        system.addRewardRates("Lakewood",80,80);
        system.addRewardRates("Bridgewood",110,50);
        system.addRewardRates("Ridgewood",100,40);

        String result =
                system.cheapestBestRatedHotel(
                        "REWARD",
                        "20200911",
                        "20200912");

        assertEquals(
                "Ridgewood, Rating: 5 and Total Rates: $140",
                result);
    }
    @Test
    public void givenRewardCustomer_WhenFindingCheapestBestRatedHotelUsingStreams_ShouldReturnRidgewood()
            throws HotelReservationException {

        HotelManage system = new HotelManage();

        system.hotels.add(
                new Hotel("Lakewood", 110, 90));

        system.hotels.add(
                new Hotel("Bridgewood", 160, 60));

        system.hotels.add(
                new Hotel("Ridgewood", 220, 150));

        system.addRatings("Lakewood", 3);
        system.addRatings("Bridgewood", 4);
        system.addRatings("Ridgewood", 5);

        system.addRewardRates("Lakewood", 80, 80);
        system.addRewardRates("Bridgewood", 110, 50);
        system.addRewardRates("Ridgewood", 100, 40);

        String result =
                system.cheapestBestRatedHotelUsingStreams(
                        "REWARD",
                        "20200911",
                        "20200912");

        assertEquals(
                "Ridgewood, Rating: 5 and Total Rates: $140",
                result);
    }
    @Test
    public void givenWrongCustomerType_ShouldThrowException() {
        HotelManage system = new HotelManage();

        system.hotels.add(
                new Hotel("Lakewood", 110, 90));

        system.hotels.add(
                new Hotel("Bridgewood", 160, 60));

        system.hotels.add(
                new Hotel("Ridgewood", 220, 150));

        system.addRatings("Lakewood", 3);
        system.addRatings("Bridgewood", 4);
        system.addRatings("Ridgewood", 5);

        system.addRewardRates("Lakewood", 80, 80);
        system.addRewardRates("Bridgewood", 110, 50);
        system.addRewardRates("Ridgewood", 100, 40);


        assertThrows(
                HotelReservationException.class,
                () -> system.cheapestBestRatedHotelUsingStreams(
                        "VIP",
                        "20200911"));
    }
    @Test
    public void givenRegularCustomer_WhenFindingCheapestBestRatedHotelUsingStreams_ShouldReturnBridgewood()
            throws HotelReservationException {

        HotelManage system = new HotelManage();

        system.hotels.add(
                new Hotel("Lakewood", 110, 90));

        system.hotels.add(
                new Hotel("Bridgewood", 150, 50));

        system.hotels.add(
                new Hotel("Ridgewood", 220, 150));

        system.addRatings("Lakewood", 3);
        system.addRatings("Bridgewood", 4);
        system.addRatings("Ridgewood", 5);

        String result =
                system.cheapestBestRatedHotelForRegularCustomerUsingStreams(
                        "20200911",
                        "20200912");

        assertEquals(
                "Bridgewood, Rating: 4 and Total Rates: $200",
                result);
    }
}
