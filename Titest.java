
/*
 * ============================================================
 * JAVA PROGRAMMING EXAM CHEAT SHEET
 * ARRAYLIST, FILE HANDLING, METHODS, SEARCH AND RECORDS
 * ============================================================
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class Titest {

    static Scanner jones = new Scanner(System.in);
    static String jonesFileName = "E1Carlito.txt";

    public static void main(String[] args) {

        // ====================================================
        // 1. VARIABLES AND USER INPUT
        // ====================================================

        String jonesName = "";
        int jonesAge = 0;
        double jonesGrade = 0.0;

        System.out.print("Enter name: ");
        jonesName = jones.nextLine();

        System.out.print("Enter age: ");
        jonesAge = jones.nextInt();
        jones.nextLine();

        System.out.print("Enter grade: ");
        jonesGrade = jones.nextDouble();
        jones.nextLine();

        System.out.println("Name: " + jonesName);
        System.out.println("Age: " + jonesAge);
        System.out.println("Grade: " + jonesGrade);


        // ====================================================
        // 2. IF, ELSE IF, ELSE
        // ====================================================

        if (jonesGrade >= 90) {
            System.out.println("Excellent");
        } else if (jonesGrade >= 75) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }


        // ====================================================
        // 3. LOOPS
        // ====================================================

        // FOR LOOP
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // WHILE LOOP
        int jonesCount = 1;

        while (jonesCount <= 5) {
            System.out.println(jonesCount);
            jonesCount++;
        }

        // DO-WHILE LOOP
        int jonesNumber = 1;

        do {
            System.out.println(jonesNumber);
            jonesNumber++;
        } while (jonesNumber <= 5);


        // ====================================================
        // 4. ARRAYLIST
        // ====================================================

        // Create an ArrayList
        ArrayList<String> jonesList = new ArrayList<>();

        // Add items
        jonesList.add("Carlito");
        jonesList.add("Jones");
        jonesList.add("BSIT");

        // Get an item by index
        System.out.println(jonesList.get(0));

        // Replace an item
        jonesList.set(1, "Smith");

        // Get the number of items
        System.out.println(jonesList.size());

        // Check if an item exists
        System.out.println(jonesList.contains("Carlito"));

        // Display all items
        for (String item : jonesList) {
            System.out.println(item);
        }

        // Remove an item by index
        jonesList.remove(2);

        // Check if empty
        System.out.println(jonesList.isEmpty());


        // ====================================================
        // 5. FILE HANDLING: WRITE TO A FILE
        // ====================================================

        // FileWriter with true appends without overwriting
        try (BufferedWriter jonesWriter =
                 new BufferedWriter(
                     new FileWriter(jonesFileName, true))) {

            jonesWriter.write("2026-001 | Jones | BSIT");
            jonesWriter.newLine();

            System.out.println("File saved!");

        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }


        // ====================================================
        // 6. FILE HANDLING: READ A FILE
        // ====================================================

        try (BufferedReader jonesReader =
                 new BufferedReader(
                     new FileReader(jonesFileName))) {

            String jonesLine;

            while ((jonesLine = jonesReader.readLine()) != null) {
                System.out.println(jonesLine);
            }

        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }


        // ====================================================
        // 7. READ FILE INTO ARRAYLIST
        // ====================================================

        ArrayList<String> jonesRecords = new ArrayList<>();

        try (BufferedReader jonesReader =
                 new BufferedReader(
                     new FileReader(jonesFileName))) {

            String jonesLine;

            while ((jonesLine = jonesReader.readLine()) != null) {
                jonesRecords.add(jonesLine);
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        // Display ArrayList records
        for (String record : jonesRecords) {
            System.out.println(record);
        }


        // ====================================================
        // 8. SEARCH AN ARRAYLIST
        // ====================================================

        String jonesSearch = "Carlito";
        boolean jonesFound = false;

        for (String item : jonesList) {

            if (item.equalsIgnoreCase(jonesSearch)) {
                System.out.println("Found: " + item);
                jonesFound = true;
                break;
            }
        }

        if (!jonesFound) {
            System.out.println("Not found.");
        }


        // ====================================================
        // 9. SPLIT A RECORD INTO FIELDS
        // ====================================================

        String jonesRecord = "2026-001 | Jones | BSIT";

        String[] jonesDetails = jonesRecord.split("\\|");

        System.out.println("Student Number: "
                + jonesDetails[0].trim());

        System.out.println("Last Name: "
                + jonesDetails[1].trim());

        System.out.println("Course: "
                + jonesDetails[2].trim());


        // ====================================================
        // 10. CALLING METHODS
        // ====================================================

        showTitle();

        showName("Carlito");

        int jonesResult = addNumbers(5, 3);
        System.out.println("Sum: " + jonesResult);

        double jonesArea = calculateArea(5, 4);
        System.out.println("Area: " + jonesArea);


        // ====================================================
        // 11. MENU USING SWITCH
        // ====================================================

        int jonesChoice = 1;

        switch (jonesChoice) {
            case 1:
                System.out.println("Add Record");
                break;

            case 2:
                System.out.println("View Records");
                break;

            case 3:
                System.out.println("Search Record");
                break;

            default:
                System.out.println("Invalid choice");
        }


        // ====================================================
        // 12. STRING VALIDATION
        // ====================================================

        String jonesInput = "";

        while (jonesInput.trim().isEmpty()) {
            System.out.print("Enter required input: ");
            jonesInput = jones.nextLine();

            if (jonesInput.trim().isEmpty()) {
                System.out.println("Input is required!");
            }
        }

        System.out.println("Input: " + jonesInput);


        // ====================================================
        // END OF MAIN
        // ====================================================

        jones.close();
    }


    // ========================================================
    // 13. METHODS
    // METHODS MUST BE OUTSIDE MAIN
    // ========================================================

    // Method 1: void, no parameters
    public static void showTitle() {
        System.out.println("JAVA METHODS");
    }

    // Method 2: void, with parameter
    public static void showName(String name) {
        System.out.println("Name: " + name);
    }

    // Method 3: returns an integer
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    // Method 4: returns a double
    public static double calculateArea(double width, double height) {
        return width * height;
    }

    // Method 5: returns a String
    public static String getMessage() {
        return "Welcome to Java";
    }

    // Method 6: method overloading
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 7: recursion
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

}
