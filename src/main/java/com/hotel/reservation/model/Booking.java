package main.java.com.hotel.reservation.model;

import java.util.Date;
import java.util.Calendar;

public class Booking {
    private int bookingId;
    private int userId;
    private int roomNumber;
    private Date checkIn;
    private Date checkOut;
    private int totalCost;

    private RoomType roomTypeAtBooking;
    private int roomPriceAtBooking;
    private int userBalanceAtBooking;

    private static int bookingCounter = 0;

    public Booking(int userId, int roomNumber, Date checkIn, Date checkOut,
            int totalCost, RoomType roomType, int roomPrice, int userBalance) {
        this.bookingId = ++bookingCounter;
        this.userId = userId;
        this.roomNumber = roomNumber;
        this.checkIn = normalizeDate(checkIn);
        this.checkOut = normalizeDate(checkOut);
        this.totalCost = totalCost;
        this.roomTypeAtBooking = roomType;
        this.roomPriceAtBooking = roomPrice;
        this.userBalanceAtBooking = userBalance;
    }

    private Date normalizeDate(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public RoomType getRoomTypeAtBooking() {
        return roomTypeAtBooking;
    }

    public int getRoomPriceAtBooking() {
        return roomPriceAtBooking;
    }

    public int getUserBalanceAtBooking() {
        return userBalanceAtBooking;
    }

    public boolean overlaps(Date otherCheckIn, Date otherCheckOut) {
        Date normalizedOtherCheckIn = normalizeDate(otherCheckIn);
        Date normalizedOtherCheckOut = normalizeDate(otherCheckOut);

        return !checkOut.before(normalizedOtherCheckIn) && !normalizedOtherCheckOut.before(checkIn);
    }

    public static int calculateNights(Date checkIn, Date checkOut) {
        Calendar calCheckIn = Calendar.getInstance();
        calCheckIn.setTime(checkIn);
        calCheckIn.set(Calendar.HOUR_OF_DAY, 0);
        calCheckIn.set(Calendar.MINUTE, 0);
        calCheckIn.set(Calendar.SECOND, 0);
        calCheckIn.set(Calendar.MILLISECOND, 0);

        Calendar calCheckOut = Calendar.getInstance();
        calCheckOut.setTime(checkOut);
        calCheckOut.set(Calendar.HOUR_OF_DAY, 0);
        calCheckOut.set(Calendar.MINUTE, 0);
        calCheckOut.set(Calendar.SECOND, 0);
        calCheckOut.set(Calendar.MILLISECOND, 0);

        long diffInMillis = calCheckOut.getTimeInMillis() - calCheckIn.getTimeInMillis();
        return (int) (diffInMillis / (1000 * 60 * 60 * 24));
    }

    @Override
    public String toString() {
        return "Booking #" + bookingId + " [User:" + userId + ", Room:" + roomNumber +
                ", " + checkIn + " to " + checkOut + ", Cost:" + totalCost + "]";
    }
}
