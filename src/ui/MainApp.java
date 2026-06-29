package ui;

import service.LibraryService;
import service.TranscationService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        while(true) {

            System.out.println("""

                    ===== LIBRARY SYSTEM =====

                    1. Register Member
                    2. Add Book
                    3. Process Loan
                    4. Return Book
                    5. Exit

                    Enter Choice:
                    """);

            int choice =
                    sc.nextInt();

            switch(choice) {

                // =========================
                // REGISTER MEMBER
                // =========================
                case 1:

                    sc.nextLine();

                    System.out.print(
                            "Enter Name: ");

                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Enter Email: ");

                    String email =
                            sc.nextLine();

                    LibraryService.registerMember(
                            name,
                            email
                    );

                    break;

                // =========================
                // ADD BOOK
                // =========================
                case 2:

                    sc.nextLine();

                    System.out.print(
                            "Enter Book Title: ");

                    String title =
                            sc.nextLine();

                    System.out.print(
                            "Enter ISBN: ");

                    String isbn =
                            sc.nextLine();

                    LibraryService.addBook(
                            title,
                            isbn
                    );

                    break;

                // =========================
                // PROCESS LOAN
                // =========================
                case 3:

                    System.out.print(
                            "Enter Member ID: ");

                    int memberId =
                            sc.nextInt();

                    System.out.print(
                            "Enter Book ID: ");

                    int bookId =
                            sc.nextInt();

                    TranscationService.processLoan(
                            memberId,
                            bookId
                    );

                    break;

                // =========================
                // RETURN BOOK
                // =========================
                case 4:

                    System.out.print(
                            "Enter Loan ID: ");

                    int loanId =
                            sc.nextInt();

                    TranscationService.returnBook(
                            loanId
                    );

                    break;

                // =========================
                // EXIT
                // =========================
                case 5:

                    System.out.println(
                            "Application Closed");

                    System.exit(0);

                    break;

                // =========================
                // INVALID CHOICE
                // =========================
                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}