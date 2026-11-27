import java.util.Scanner;

public class Main {
    public static void displaySeats(int row, int column, char[][] seats) {
        System.out.println("o mean >> Available to reserve  ");
        System.out.println("x mean >> NOT Available  to reserve  ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println(" ");
        }

    }

    public static void bookSeat(int row, int column, char[][] seats) {
        Scanner scan = new Scanner(System.in);

        System.out.println("please enter number of row you need it  ");
        int selectedRow = scan.nextInt();
        System.out.println("please enter number of column you need it  ");
        int selectedColumn = scan.nextInt();
        if (selectedRow > row || selectedRow <= 0) {
            System.out.println("please enter vaild number  row" + 1 + " to  " + row);
        } else if (selectedColumn > column || selectedColumn <= 0) {
            System.out.println("please enter vaild number  column " + 1 + " to " + column);
        } else {
            if (seats[selectedRow - 1][selectedColumn - 1] == 'x') {
                System.out.println("WE ARE SORRY THIS SEAT RESERVED PLEASE SLECT ANOTHER ONE");
            } else {
                seats[selectedRow - 1][selectedColumn - 1] = 'x';
                System.out.println("Sucess Reserved");
            }
        }


    }

    public static void cancelBooking(int row, int column, char[][] seats) {
        Scanner scan = new Scanner(System.in);

        System.out.println("please enter number of row you need to cancel  ");
        int selectedRow = scan.nextInt();
        System.out.println("please enter number of column you need to cancel");
        int selectedColumn = scan.nextInt();

        if (selectedRow > row || selectedRow <= 0) {
            System.out.println("please enter vaild number  to cancel  row" + 1 + " to  " + row);
        } else if (selectedColumn > column || selectedColumn <= 0) {
            System.out.println("please enter vaild number to cancel  column" + 1 + " to  " + column);
        } else {
            if (seats[selectedRow - 1][selectedColumn - 1] == 'x') {
                System.out.println("Cancel done and ");
                seats[selectedRow - 1][selectedColumn - 1] = 'o';
            } else {

                System.out.println("this seat not reserved before please check the number ro cancel");
            }
        }
    }

    public static void ShowAllMovies(String[] movieNames) {
        System.out.println("OUR MAIN MOVIE FOR THIS NIGHT :-");
        for (int i = 0; i < movieNames.length; i++) {
            System.out.println(i + 1 + "-" + movieNames[i]);

        }
        System.out.println(" ");
    }

    public static void ShowNumberOfAvailableAndBooked(int row, int column, char[][] seat) {
        int available = 0;
        int booked = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                if (seat[i][j] == 'o') {
                    available++;
                } else {
                    booked++;
                }

            }

        }
        System.out.println("Number of available = " + available);
        System.out.println("Number of booked = " + booked);
    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean valideInputRow = false;
        boolean valideInputCol = false;
        char[][] seats = null;
        int row;
        int column;
        System.out.println("Welcome to our cinema! We’re so happy to have you with us today  ");
        do {
            System.out.println("please enter Number of row  ");
            row = scan.nextInt();

            if (row <= 0) {
                valideInputRow = false;
                System.out.println("please enter vaid number  ");

            } else {
                valideInputRow = true;
            }
            System.out.println("please enter Number of column  ");
            System.out.println(" ");
            column = scan.nextInt();
            if (column <= 0) {
                System.out.println("please enter vaid number  ");
                System.out.println(" ");
                valideInputCol = false;
            } else {
                valideInputCol = true;
            }
        } while (!valideInputRow || !valideInputCol);


        if (valideInputRow && valideInputCol) {
            seats = new char[row][column];
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < column; j++) {
                    seats[i][j] = 'o';

                }
            }
        }


        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};
        while (valideInputCol && valideInputRow) {
            System.out.println(" ");
            System.out.println("please slect from our menu what are you need ? ");
            System.out.println(" ");
            System.out.println("1 - Display Seats");
            System.out.println("2 - Book Seat");
            System.out.println("3 - Cancel Booking");
            System.out.println("4 - Show all movies");
            System.out.println("5 - Show number of available and booked seats");
            System.out.println("0 - Exit");
            int selectedNumber = scan.nextInt();
            switch (selectedNumber) {
                case 1:
                    displaySeats(row, column, seats);
                    break;
                case 2:
                    bookSeat(row, column, seats);
                    break;
                case 3:
                    cancelBooking(row, column, seats);
                    break;
                case 4:
                    ShowAllMovies(movieNames);
                    break;
                case 5:
                    ShowNumberOfAvailableAndBooked(row, column, seats);
                    break;
                case 0:
                    System.out.println("Exit");
                    System.out.println("Goodbye thanks for use our Program");
                    return;
                default:
                    System.out.println("Invalid Select");
                    break;
            }


        }
    }
}