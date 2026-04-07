import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] hotel = new int[7][5];

        hotel[1][3] = 1; // Floor 2, Room 4
        hotel[0][1] = 1; // Floor 1, Room 2
        hotel[0][4] = 1; // Floor 1, Room 5

        int choice;

        while (true) {
            System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
            System.out.println("1. View Rooms");
            System.out.println("2. Check In");
            System.out.println("3. Check Out");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms(hotel);
                    break;

                case 2:
                    checkIn(hotel, sc);
                    break;

                case 3:
                    checkOut(hotel, sc);
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void viewRooms(int[][] hotel) {
        System.out.println("\nRoom Status (0 = Available, 1 = Occupied)\n");

        for (int i = 6; i >= 0; i--) {
            System.out.print("Floor " + (i + 1) + ": ");
            for (int j = 0; j < 5; j++) {
                System.out.print("[" + hotel[i][j] + "]");
            }
            System.out.println();
        }
    }

    public static void checkIn(int[][] hotel, Scanner sc) {
        System.out.print("Enter floor (1-7): ");
        int floor = sc.nextInt();

        System.out.print("Enter room (1-5): ");
        int room = sc.nextInt();

        if (isValid(floor, room)) {
            if (hotel[floor - 1][room - 1] == 0) {
                hotel[floor - 1][room - 1] = 1;
                System.out.println("Check-in successful!");
            } else {
                System.out.println("Room already occupied.");
            }
        } else {
            System.out.println("Invalid input.");
        }
    }

    public static void checkOut(int[][] hotel, Scanner sc) {
        System.out.print("Enter floor (1-7): ");
        int floor = sc.nextInt();

        System.out.print("Enter room (1-5): ");
        int room = sc.nextInt();

        if (isValid(floor, room)) {
            if (hotel[floor - 1][room - 1] == 1) {
                hotel[floor - 1][room - 1] = 0;
                System.out.println("Check-out successful!");
            } else {
                System.out.println("Room already empty.");
            }
        } else {
            System.out.println("Invalid input.");
        }
    }

    public static boolean isValid(int floor, int room) {
        return floor >= 1 && floor <= 7 && room >= 1 && room <= 5;
    }
}