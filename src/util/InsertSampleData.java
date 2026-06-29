package util;

import connection.ConnectionManager;

import java.sql.Connection;
import java.sql.Statement;

public class InsertSampleData {

    public static void main(String[] args) {

        try (
                Connection conn =
                        ConnectionManager.getConnection();

                Statement stmt =
                        conn.createStatement()
        ) {

            // MEMBERS
            stmt.executeUpdate(
                    """
                    INSERT INTO Members(Name, Email)
                    VALUES
                    ('Rahul', 'rahul@gmail.com')
                    """
            );

            stmt.executeUpdate(
                    """
                    INSERT INTO Members(Name, Email)
                    VALUES
                    ('Aman', 'aman@gmail.com')
                    """
            );

            // BOOKS
            stmt.executeUpdate(
                    """
                    INSERT INTO Books
                    (Title, ISBN, Available)
                    
                    VALUES
                    ('Java Programming',
                    'ISBN101',
                    true)
                    """
            );

            stmt.executeUpdate(
                    """
                    INSERT INTO Books
                    (Title, ISBN, Available)
                    
                    VALUES
                    ('Database Systems',
                    'ISBN102',
                    true)
                    """
            );

            System.out.println(
                    "Sample Data Inserted");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}