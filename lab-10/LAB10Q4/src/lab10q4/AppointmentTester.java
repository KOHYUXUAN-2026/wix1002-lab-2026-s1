package lab10q4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class AppointmentTester {

    public static void main(String[] args) {
        String file = "appointments.txt";

        // Reset the file with three existing appointments
        try (PrintWriter out = new PrintWriter(file)) {
            out.println("15 12 2026 9 11");
            out.println("15 12 2026 14 16");
            out.println("16 12 2026 10 12");

        } catch (FileNotFoundException e) {
            System.out.println("Cannot write " + file);
            return;
        }

        show(file);

        // Store the new appointment requests
        int[][] requests = {
            {15, 12, 2026, 10, 12},
            {15, 12, 2026, 11, 14},
            {15, 12, 2026, 8, 17},
            {16, 12, 2026, 9, 10},
            {17, 12, 2026, 9, 11},
            {15, 12, 2026, 12, 13},
            {15, 12, 2026, 16, 24},
            {15, 12, 2026, 13, 13},
            {31, 4, 2027, 9, 10}
        };

        // Check each appointment request
        for (int[] r : requests) {

            String asked = r[0] + "/" + r[1] + "/" + r[2]+ " " + r[3] + "-" + r[4];

            try {
                Appointment a = new Appointment(r[0], r[1], r[2], r[3], r[4], file);

                // Use the Searchable interface to check availability
                boolean free = a.search(r[3], r[4]);

                // Save the appointment if the time is available
                System.out.printf("%-17s search: %-5s -> %s%n",
                                  asked, free, free && a.save()? ("added " + a): "not added (clash)");

            } catch (IllegalArgumentException e) {
                // Display an error message for invalid input
                System.out.printf("%-17s rejected: %s%n",asked, e.getMessage());
            }
        }
        // Display the updated appointment file
        show(file);
    }

    // Read and display all appointments in the file
    private static void show(String fileName) {
        System.out.println("--- " + fileName + " ---");

        try (Scanner in = new Scanner(new File(fileName))) {
            while (in.hasNextLine()) {
                System.out.println(in.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println(fileName + " was not found");
        }
    }
}
