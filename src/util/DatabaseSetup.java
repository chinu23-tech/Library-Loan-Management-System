package util;

import connection.ConnectionManager;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void main(String[] args) {

        try (
                Connection conn =
                        ConnectionManager.getConnection();

                Statement stmt =
                        conn.createStatement()
        ) {

            // MEMBERS TABLE
            stmt.executeUpdate(
                    """
                    CREATE TABLE Members(
                    
                        MemberID INT PRIMARY KEY
                        GENERATED ALWAYS AS IDENTITY,
                        
                        Name VARCHAR(100),
                        
                        Email VARCHAR(100) UNIQUE,
                        
                        ActiveLoans INT DEFAULT 0
                    )
                    """
            );

            // BOOKS TABLE
            stmt.executeUpdate(
                    """
                    CREATE TABLE Books(
                    
                        BookID INT PRIMARY KEY
                        GENERATED ALWAYS AS IDENTITY,
                        
                        Title VARCHAR(200),
                        
                        ISBN VARCHAR(50) UNIQUE,
                        
                        Available BOOLEAN
                    )
                    """
            );

            // LOANS TABLE
            stmt.executeUpdate(
                    """
                    CREATE TABLE Loans(
                    
                        LoanID INT PRIMARY KEY
                        GENERATED ALWAYS AS IDENTITY,
                        
                        MemberID INT,
                        
                        BookID INT,
                        
                        LoanDate DATE,
                        
                        ReturnDate DATE,
                        
                        FOREIGN KEY(MemberID)
                        REFERENCES Members(MemberID),
                        
                        FOREIGN KEY(BookID)
                        REFERENCES Books(BookID)
                    )
                    """
            );

            // INDEXES
            stmt.executeUpdate(
                    "CREATE INDEX idx_isbn ON Books(ISBN)"
            );

            stmt.executeUpdate(
                    "CREATE INDEX idx_member ON Loans(MemberID)"
            );

            stmt.executeUpdate(
                    "CREATE INDEX idx_return ON Loans(ReturnDate)"
            );

            System.out.println(
                    "All Tables Created Successfully");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}