package mvc.hotel.models;

import java.math.BigDecimal;

public class Room {
    private int id;
    private int hotelId;
    private String number;
    private String description;
    private int seats;
    private BigDecimal pricePerDay;
    private boolean underRepair;


    public Room() {}



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHotelId() {
        return hotelId;
    }

    public void setHotelId(int hotelId) {
        this.hotelId = hotelId;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public BigDecimal getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(BigDecimal pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public boolean isUnderRepair() {
        return underRepair;
    }

    public void setUnderRepair(boolean underRepair) {
        this.underRepair = underRepair;
    }
}