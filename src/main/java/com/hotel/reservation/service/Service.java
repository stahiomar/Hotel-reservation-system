package main.java.com.hotel.reservation.service;

import java.util.ArrayList;
import java.util.Date;

import main.java.com.hotel.reservation.model.Booking;
import main.java.com.hotel.reservation.model.Room;
import main.java.com.hotel.reservation.model.RoomType;
import main.java.com.hotel.reservation.model.User;

public class Service {
    ArrayList<Room> rooms;
    ArrayList<User> users;
    ArrayList<Booking> bookings;

    public Service() {
        this.rooms = new ArrayList<>();
        this.users = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    // Creates a room if it dosent exist, or updates an existing room.
    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        try {
            if (roomNumber <= 0 || roomType == null || roomPricePerNight < 0) {
                throw new IllegalArgumentException("Invalid room parameters");
            }

            Room existingRoom = findRoomByNumber(roomNumber);

            if (existingRoom != null) {
                existingRoom.setRoomType(roomType);
                existingRoom.setPricePerNight(roomPricePerNight);
                System.out.println("Room " + roomNumber + " updated successfully.");
            } else {
                Room newRoom = new Room(roomNumber, roomType, roomPricePerNight);
                rooms.add(0, newRoom);
                System.out.println("Room " + roomNumber + " created successfully.");
            }
        } catch (Exception e) {
            System.out.println("Error setting room: " + e.getMessage());
        }
    }

    // Creates a user if it doesnt exist, or updates an existing user's balance.
    public void setUser(int userId, int balance) {
        if (userId <= 0 || balance < 0) {
            System.out.println("Error: Invalid user parameters");
            return;
        }

        User existingUser = findUserById(userId);

        if (existingUser != null) {
            existingUser.setBalance(balance);
            System.out.println("User " + userId + " updated successfully.");
        } else {
            User newUser = new User(userId, balance);
            users.add(0, newUser);
            System.out.println("User " + userId + " created successfully.");
        }
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        try {
            if (checkOut.before(checkIn) || checkOut.equals(checkIn)) {
                throw new IllegalArgumentException("Check-out date must be after check-in date");
            }

            User user = findUserById(userId);
            if (user == null) {
                throw new IllegalArgumentException("User with ID " + userId + " not found");
            }

            Room room = findRoomByNumber(roomNumber);
            if (room == null) {
                throw new IllegalArgumentException("Room with number " + roomNumber + " not found");
            }

            // Calulate total cost
            int nights = Booking.calculateNights(checkIn, checkOut);
            int totalCost = nights * room.getPricePerNight();

            if (user.getBalance() < totalCost) {
                throw new IllegalArgumentException(
                        "Insufficient balance. Required: " + totalCost + ", Available: " + user.getBalance());
            }

            if (!isRoomAvailable(roomNumber, checkIn, checkOut)) {
                throw new IllegalArgumentException("Room " + roomNumber + " is not available for the specified period");
            }

            Booking booking = new Booking(
                    userId,
                    roomNumber,
                    checkIn,
                    checkOut,
                    totalCost,
                    room.getRoomType(),
                    room.getPricePerNight(),
                    user.getBalance());

            user.deductBalance(totalCost);
            bookings.add(0, booking);

            System.out.println("Booking successful! User " + userId + " booked Room " + roomNumber +
                    " for " + nights + " night(s). Total cost: " + totalCost +
                    ". Remaining balance: " + user.getBalance());

        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    public void printAll() {
        System.out.println("\n========== ALL ROOMS ==========");
        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
        } else {
            for (Room room : rooms) {
                System.out.println(room);
            }
        }

        System.out.println("\n========== ALL BOOKINGS ==========");
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
        } else {
            for (Booking booking : bookings) {
                System.out.println(booking);
            }
        }
        System.out.println("==================================\n");
    }

    public void printAllUsers() {
        System.out.println("\n========== ALL USERS ==========");
        if (users.isEmpty()) {
            System.out.println("No usrs available.");
        } else {
            for (User user : users) {
                System.out.println(user);
            }
        }
        System.out.println("================================\n");
    }

    // Helpr method to find a room by its number
    private Room findRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    private User findUserById(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }

    // Helpr method to check if a room is available for a given period
    private boolean isRoomAvailable(int roomNumber, Date checkIn, Date checkOut) {
        for (Booking booking : bookings) {
            if (booking.getRoomNumber() == roomNumber && booking.overlaps(checkIn, checkOut)) {
                return false;
            }
        }
        return true;
    }
}
