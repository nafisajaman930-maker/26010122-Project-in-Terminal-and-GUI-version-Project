import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("LOGIN SYSTEM");

        System.out.print("Enter Username: ");
        String user = input.nextLine();

        System.out.print("Enter Password: ");
        String pass = input.nextLine();

        if (!user.equals("admin") || !pass.equals("1234")) {
            System.out.println("Invalid Login!");
            input.close();
            return;
        }

        System.out.println("Login Successful!");

        while (true) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Patient Registration");
            System.out.println("2. Doctor Information");
            System.out.println("3. Appointment Booking");
            System.out.println("4. Bill Calculation");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(input.nextLine());

            if (choice == 0) {
                System.out.println("Thank You!");
                break;
            }

            switch (choice) {

                case 1:
                    while (true) {
                        System.out.println("\nPATIENT REGISTRATION");
                        System.out.println("1. Register Patient");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int p = Integer.parseInt(input.nextLine());

                        if (p == 0) break;

                        if (p == 1) {
                            System.out.print("Enter Patient Name: ");
                            String name = input.nextLine();

                            System.out.print("Enter Age: ");
                            int age = Integer.parseInt(input.nextLine());

                            System.out.print("Enter Disease: ");
                            String disease = input.nextLine();

                            System.out.println("Patient Registered Successfully!");
                            System.out.println("Name: " + name);
                            System.out.println("Age: " + age);
                            System.out.println("Disease: " + disease);
                        } else {
                            System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                case 2:
                    while (true) {
                        System.out.println("\nDOCTOR INFORMATION");
                        System.out.println("1. View Doctor");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int d = Integer.parseInt(input.nextLine());

                        if (d == 0) break;

                        if (d == 1) {
                            System.out.println("Doctor Name: Dr. Gani");
                            System.out.println("Specialist: Medicine");
                            System.out.println("Consultation Fee: 700 BDT");
                        } else {
                            System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                case 3:
                    while (true) {
                        System.out.println("\nAPPOINTMENT BOOKING");
                        System.out.println("1. Book Appointment");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int a = Integer.parseInt(input.nextLine());

                        if (a == 0) break;

                        if (a == 1) {
                            System.out.print("Enter Patient Name: ");
                            String name = input.nextLine();

                            System.out.print("Enter Appointment Date: ");
                            String date = input.nextLine();

                            System.out.println("Appointment Booked Successfully!");
                            System.out.println("Patient Name: " + name);
                            System.out.println("Date: " + date);
                        } else {
                            System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                case 4:
                    while (true) {
                        System.out.println("\nBILL CALCULATION");
                        System.out.println("1. Calculate Bill");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int b = Integer.parseInt(input.nextLine());

                        if (b == 0) break;

                        if (b == 1) {
                            System.out.print("Enter Room Charge: ");
                            double room = Double.parseDouble(input.nextLine());

                            double doctorFee = 700;
                            double total = room + doctorFee;

                            System.out.println("Doctor Fee: " + doctorFee + " BDT");
                            System.out.println("Room Charge: " + room + " BDT");
                            System.out.println("Total Bill: " + total + " BDT");
                        } else {
                            System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        input.close();
    }
}