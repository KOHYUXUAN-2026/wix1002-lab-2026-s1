package lab10q4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class Appointment implements Searchable {

    private int day, month, year, startTime, endTime;
    private String fileName;

    // Initialize the appointment details and check the input
    public Appointment(int day, int month, int year,int startTime, int endTime, String fileName) {

        // Check whether the date is valid
        try {
            LocalDate.of(year, month, day);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("Invalid date " + day + "/" + month + "/" + year);
        }

        // Check whether the appointment time is valid
        checkTimes(startTime, endTime);

        this.day = day;
        this.month = month;
        this.year = year;
        this.startTime = startTime;
        this.endTime = endTime;
        this.fileName = fileName;
    }

    // Check that the start and end times are within the valid range
    private static void checkTimes(int start, int end) {
        if (start < 0 || end > 24 || start >= end) {
            throw new IllegalArgumentException(
                "Invalid time " + start + " to " + end
                + ": use whole hours with 0 <= start < end <= 24");
        }
    }

    // Check whether the requested time is available on this date
    @Override
    public boolean search(int start, int end) {
        checkTimes(start, end);

        // Read the existing appointments from the file
        try (Scanner in = new Scanner(new File(fileName))) {
            while (in.hasNextLine()) {
                String[] f = in.nextLine().trim().split("\\s+");

                // Skip lines that do not contain five values
                if (f.length != 5) {
                    continue;
                }

                try {
                    int d = Integer.parseInt(f[0]);
                    int m = Integer.parseInt(f[1]);
                    int y = Integer.parseInt(f[2]);
                    int s = Integer.parseInt(f[3]);
                    int e = Integer.parseInt(f[4]);

                    // Check for overlapping appointments on the same date
                    if (d == day && m == month && y == year&& start < e && s < end) {
                        return false;
                    }
                } catch (NumberFormatException ex) {
                    // Skip lines that do not contain valid numbers
                }
            }

        } catch (FileNotFoundException e) {
            return true;       //no stored appointment details.no overlap
        }

        // No overlapping appointment was found
        return true;
    }

    // Save the appointment only if the time is available
    public boolean save() {

        // Check the availability before saving
        if (!search(startTime, endTime)) {
            return false;
        }

        // Append the new appointment to the file
        try (PrintWriter out = new PrintWriter(new FileOutputStream(fileName, true))) {

            out.println(day + " " + month + " " + year + " " + startTime + " " + endTime);

        } catch (FileNotFoundException e) {
            System.out.println("Cannot write " + fileName);
            return false;
        }

        return true;
    }

    // Display the appointment details in a readable format
    @Override
    public String toString() {
        return String.format("%02d/%02d/%d %02d:00-%02d:00",
                day, month, year, startTime, endTime);
    }
}
