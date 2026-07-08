import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
import java.sql.ResultSet;


public class HotelReservationSystem {
    private static final String url = "jdbc:mysql://localhost:3307/hotel";
    private static final String username = "root";
    private static final String password = "kamal@123";

    public static void main(String[] args) throws SQLException , ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        try{
            Connection connection = DriverManager.getConnection(url, username, password);

            while(true){
                System.out.println();
                System.out.println("Hotel Reservation System");
                Scanner scanner = new Scanner(System.in);
                System.out.println("1. Reserve a Room ");
                System.out.println("2. View Reservations ");
                System.out.println("3. Get Room Number ");
                System.out.println("4. Update reservations ");
                System.out.println("5. Delete reservations ");
                System.out.println("0. Exit");
                System.out.println("Enter your choice: ");
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        reserveRoom(connection, scanner);
                        break;
                    case 2:
                        viewReservations(connection);
                        break;
                    case 3:
                        getRoomNumber(connection, scanner);
                        break;
                    case 4:
                        updateReservation(connection, scanner);
                        break;
                    case 5:
                        deleteReservation(connection, scanner);
                        break;
                    case 0:
                        exit();
                        scanner.close();
                        return;
                    default:
                        System.out.println("Wrong choice");

                }
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }catch(InterruptedException e){
            throw new RuntimeException(e);
        }
    }


    public  static void reserveRoom(Connection connection, Scanner scanner){
        try{
            System.out.println(" Enter Guest Name: ");
            String guestName = scanner.next();
            scanner.nextLine();
            System.out.println(" Enter Room Number: ");
            int roomNumber = scanner.nextInt();
            System.out.println("Enter Contact Number: ");
            String contactNumber = scanner.next();

            String query = "insert into reservations (guest_name, room_number, contact_number) values (' " +guestName +"' ,"+roomNumber+",' "+contactNumber+"' )";
            try(Statement statement = connection.createStatement()){
                int affectedRows = statement.executeUpdate(query);

                if(affectedRows > 0){
                    System.out.println("Reservation successful");
                }else{
                    System.out.println("Reservation failed");
                }

            }


        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static void viewReservations(Connection connection) throws SQLException{
        String query = "select * from reservations";
        try(Statement statement = connection.createStatement()){
            ResultSet resultSet = statement.executeQuery(query);

            System.out.println("Reservations are .....");
            System.out.println("+----------------+------------------+-------------+-----------------+----------------------+");
            System.out.println("| Reservation Id | Guest            | Room Number | Contact Number  | Reservation Date    |  ");
            System.out.println("+----------------+------------------+-------------+-----------------+----------------------+");


            while(resultSet.next()){
                int reservationId = resultSet.getInt("reservation_id");
                String guestName = resultSet.getString("guest_name");
                int roomNumber = resultSet.getInt("room_number");
                String contactNumber = resultSet.getString("contact_number");
                String reservationDate = resultSet.getTimestamp("reservation_date").toString();

                System.out.printf("| %-14d | %-16s | %-11d | %-15s | %-18s |\n", reservationId, guestName, roomNumber, contactNumber, reservationDate);


            }
            System.out.println("+----------------+------------------+-------------+-----------------+---------------------+");
        }
    }

    private static void getRoomNumber(Connection connection, Scanner scanner) throws SQLException{
        try{
            System.out.println("Enter Reservation ID: ");
            int reservationId = scanner.nextInt();
            String query = "select * from reservations where reservation_id = " + reservationId;

            try(Statement statement = connection.createStatement()){
                ResultSet resultSet = statement.executeQuery(query);

                if(resultSet.next()){
                    int roomNumber = resultSet.getInt("room_number");
                    System.out.println("Room Number : " + roomNumber);
                }else{
                    System.out.println("Room Number not found");
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    private static void updateReservation(Connection connection, Scanner scanner) throws SQLException{
        try{
            System.out.println("Enter Reservation Id to update: ");
            int reservationId = scanner.nextInt();

            if(!reservationExists(connection,reservationId)){
                System.out.println("Reservation ID not found");
                return;
            }

            System.out.println("Enter New Guest Name: ");
            String guestName = scanner.next();
            System.out.println("Enter New Room Number: ");
            int roomNumber = scanner.nextInt();
            System.out.println("Enter New Contact Number: ");
            String contactNumber = scanner.next();


            String query = "update reservations set guest_name ='"+guestName+ "', room_number = "+ roomNumber +", contact_number ='"+ contactNumber+"'where reservation_id = "+reservationId;
            try(Statement statement = connection.createStatement()){
                int affectedRows = statement.executeUpdate(query);

                if(affectedRows > 0){
                    System.out.println("Reservation Updated Successfully");
                }else{
                    System.out.println("Reservation failed");
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    private static void deleteReservation(Connection connection, Scanner scanner) throws SQLException{
        System.out.println("Enter Reservation Id to delete: ");
        int reservationId = scanner.nextInt();

        if(!reservationExists(connection,reservationId)){
            System.out.println("Reservation ID not found");
            return;
        }
        String query = "delete from reservations where reservation_id = " + reservationId;
        try(Statement statement = connection.createStatement()){
            int affectedRows = statement.executeUpdate(query);

            if(affectedRows > 0){
                System.out.println("Reservation Deleted Successfully");
            }else {
                System.out.println("Deletion failed");
            }
        }
    }

    private static boolean reservationExists(Connection connection, int reservationId){
        try{
            String query = "select * from reservations where reservation_id = " + reservationId;

            try(Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)){

                return resultSet.next();


            }
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    public static void exit() throws InterruptedException{
        System.out.println("Exiting Program");
        int i =5;
        while(i!=0){
            System.out.println(".");
            Thread.sleep(500);
            i--;
        }
        System.out.println();
        System.out.println("Thank You For Using Hotel Reservation System !");
    }
}
