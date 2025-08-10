package bd.edu.seu;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        RandomAccessFile username_and_password = new RandomAccessFile("username_and_password.txt", "rw");
        RandomAccessFile studentInfoFile = new RandomAccessFile("studentInformation.txt", "rw");
        RandomAccessFile advisedCourseFile = new RandomAccessFile("advisedCourse.txt", "rw");
        while(true){
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            boolean loginCredentials = false;

            String line;
            while((line = username_and_password.readLine()) != null){
                String[] tempArr = line.split(" ");
                if(tempArr[0].equals(username) && tempArr[1].equals(password)){
                    loginCredentials = true;
                }
            }
            if(!loginCredentials){
                System.out.println("Username or Password is incorrect!");
            }
            if(loginCredentials){
                break;
            }
            username_and_password.seek(0);
        }

        while (true){
            System.out.println("1. All students information");
            System.out.println("2. Search students information");
            System.out.println("3. Add student information");
            System.out.println("4. Add student to courses");
            System.out.println("5. Search assigned courses with ID");
            System.out.println("6. exit");
            System.out.print("Select an option: ");
            String selectedOption = scanner.nextLine();

            switch (selectedOption){
                case "1":
                    allStudentInformation(studentInfoFile);
                    break;
                case "2":
                    searchStudentInformation(scanner, studentInfoFile);
                    break;
                case "3":
                    addStudentInformation(scanner, studentInfoFile);
                    break;
                case "4":
                    addCourse(scanner, advisedCourseFile);
                    break;
                case "5":
                    findCourseWithID(scanner, advisedCourseFile);
                    break;
                case "6":
                    return;
            }
        }
    }

    static void allStudentInformation(RandomAccessFile studentInfoFile) throws IOException {
        studentInfoFile.seek(0);
        String line;
        while((line = studentInfoFile.readLine()) != null){
            String[] lineArr = line.split(", ");
            System.out.println("......................");
            System.out.println("ID: " + lineArr[0]);
            System.out.println("Name: " + lineArr[1]);
            System.out.println("Program: " + lineArr[2]);
            System.out.println("Batch: " + lineArr[3]);
            System.out.println("CGPA: " + lineArr[4]);
            System.out.println("......................");
        }
    }

    static void searchStudentInformation (Scanner scanner, RandomAccessFile studentInfoFile) throws IOException{
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        studentInfoFile.seek(0);
        String line;
        System.out.println(".......Search Result........");
        while((line = studentInfoFile.readLine()) != null){
            String[] lineArr = line.split(", ");
            if(lineArr[0].equals(id)){
                System.out.println("ID: " + lineArr[0]);
                System.out.println("Name: " + lineArr[0]);
                System.out.println("Program: " + lineArr[0]);
                System.out.println("Batch: " + lineArr[0]);
                System.out.println("CGPA: " + lineArr[0]);
                System.out.println("......................");
            }
        }
    }
    static void addStudentInformation(Scanner scanner, RandomAccessFile studentInfoFile) throws IOException {
        studentInfoFile.seek(studentInfoFile.length());
        System.out.println("Enter Student ID, Name, Program, Batch,  and CGPA (sequentially separating with comma. Type Exit to go to main menu):");
        String line = scanner.nextLine();
        if(line.equals("exit")){
            return;
        }
        studentInfoFile.writeBytes(line + "\n");
    }



    static void addCourse(Scanner scanner, RandomAccessFile advisedCourseFile) throws IOException{
        System.out.print("Enter a student ID: ");
        String id = scanner.nextLine();
        System.out.println("Enter course codes you want to add (separating with space):");
        String courseLine = scanner.nextLine();
        String line = id + "-" + courseLine + "\n";
        advisedCourseFile.seek(advisedCourseFile.length());
        advisedCourseFile.writeBytes(line);
    }

    static void findCourseWithID(Scanner scanner, RandomAccessFile advisedCoursesFile) throws IOException{
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Registered Courses: ");
        advisedCoursesFile.seek(0);
        String line;
        while((line = advisedCoursesFile.readLine()) != null){
            String[] lineArr = line.split("-");
            if(lineArr[0].equals(id)){
                String courses = lineArr[1];
                System.out.print(courses + " ");
            }
        }
        System.out.println("\n");
    }
}