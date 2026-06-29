package service;

import connection.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class LibraryService {

    // REGISTER MEMBER
    public static void registerMember(
            String name,
            String email) {

        try (
                Connection conn =
                        ConnectionManager.getConnection()
        ) {

            String query =
                    """
                    INSERT INTO Members
                    (Name, Email)

                    VALUES (?, ?)
                    """;

            PreparedStatement pstmt =
                    conn.prepareStatement(query);

            pstmt.setString(1, name);

            pstmt.setString(2, email);

            pstmt.executeUpdate();

            System.out.println(
                    "Member Registered");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // ADD BOOK
    public static void addBook(
            String title,
            String isbn) {

        try (
                Connection conn =
                        ConnectionManager.getConnection()
        ) {

            String query =
                    """
                    INSERT INTO Books
                    (Title, ISBN, Available)

                    VALUES (?, ?, true)
                    """;

            PreparedStatement pstmt =
                    conn.prepareStatement(query);

            pstmt.setString(1, title);

            pstmt.setString(2, isbn);

            pstmt.executeUpdate();

            System.out.println(
                    "Book Added");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}