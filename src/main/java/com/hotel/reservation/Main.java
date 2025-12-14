package main.java.com.hotel.reservation;

import java.util.Calendar;
import java.util.Date;

import main.java.com.hotel.reservation.model.RoomType;
import main.java.com.hotel.reservation.service.Service;

public class Main {
    public static void main(String[] args) {
        Service service = new main.java.com.hotel.reservation.service.Service();

        System.out.println("=== Hotel Reservation System Test Case ===\n");

        System.out.println("--- Creating Rooms ---");
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        System.out.println("\n--- Creating Users ---");
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        Date date1 = createDate(2026, 6, 30);
        Date date2 = createDate(2026, 7, 7);
        Date date3 = createDate(2026, 7, 8);
        Date date4 = createDate(2026, 7, 9);

        // Test Case 1: User 1 tries booking Room 2 from 30/06/2026 to 07/07/2026 (7
        // nights)
        System.out.println("\n--- Test Case 1 ---");
        System.out.println("User 1 tries booking Room 2 from 30/06/2026 to 07/07/2026 (7 nights)");
        service.bookRoom(1, 2, date1, date2);

        // Test Case 2: User 1 tries booking Room 2 from 07/07/2026 to 30/06/2026
        // (invalid dates)
        System.out.println("\n--- Test Case 2 ---");
        System.out.println("User 1 tries booking Room 2 from 07/07/2026 to 30/06/2026 (invalid dates)");
        service.bookRoom(1, 2, date2, date1);

        // Test Case 3
        System.out.println("\n--- Test Case 3 ---");
        System.out.println("User 1 tries booking Room 1 from 07/07/2026 to 08/07/2026 (1 night)");
        service.bookRoom(1, 1, date2, date3);

        // Test Case 4: User 2 tries booking Room 1 from 07/07/2026 to 09/07/2026 (2
        // nights)
        System.out.println("\n--- Test Case 4 ---");
        System.out.println("User 2 tries booking Room 1 from 07/07/2026 to 09/07/2026 (2 nights)");
        service.bookRoom(2, 1, date2, date4);

        /*
         * Test Case 5: User 2 tries booking Room 3 from 07/07/2026 to 08/07/2026 (1
         * night)
         */
        System.out.println("\n--- Test Case 5 ---");
        System.out.println("User 2 tries booking Room 3 from 07/07/2026 to 08/07/2026 (1 night)");
        service.bookRoom(2, 3, date2, date3);

        // Test Case 6: setRoom(1, suite, 10000)
        System.out.println("\n--- Test Case 6 ---");
        System.out.println("Updating Room 1 to SUITE type with price 10000");
        service.setRoom(1, RoomType.SUITE, 10000);

        // Print all data
        System.out.println("\n--- Final Results ---");
        service.printAll();
        service.printAllUsers();
    }

    private static Date createDate(int year, int month, int day) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month - 1);
        cal.set(Calendar.DAY_OF_MONTH, day);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }
}
