package service;

import connection.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;

public class TranscationService {

    // =========================
    // PROCESS LOAN
    // =========================
    public static void processLoan(
            int memberId,
            int bookId) {

        Connection conn = null;

        try {

            conn =
                    ConnectionManager.getConnection();

            // START TRANSACTION
            conn.setAutoCommit(false);

            // CHECK BOOK AVAILABILITY
            String checkBook =
                    """
                    SELECT Available
                    FROM Books
                    WHERE BookID=?
                    """;

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkBook);

            checkStmt.setInt(1, bookId);

            ResultSet rs =
                    checkStmt.executeQuery();

            if(rs.next()) {

                boolean available =
                        rs.getBoolean("Available");

                if(available) {

                    // UPDATE BOOK STATUS
                    String updateBook =
                            """
                            UPDATE Books
                            SET Available=false
                            WHERE BookID=?
                            """;

                    PreparedStatement updateStmt =
                            conn.prepareStatement(updateBook);

                    updateStmt.setInt(1, bookId);

                    updateStmt.executeUpdate();

                    // SAVEPOINT
                    Savepoint sp =
                            conn.setSavepoint();

                    // INSERT LOAN
                    String insertLoan =
                            """
                            INSERT INTO Loans
                            (MemberID, BookID, LoanDate)

                            VALUES
                            (?, ?, CURRENT_DATE)
                            """;

                    PreparedStatement loanStmt =
                            conn.prepareStatement(insertLoan);

                    loanStmt.setInt(1, memberId);

                    loanStmt.setInt(2, bookId);

                    loanStmt.executeUpdate();

                    // UPDATE MEMBER LOAN COUNT
                    String updateMember =
                            """
                            UPDATE Members
                            SET ActiveLoans =
                            ActiveLoans + 1

                            WHERE MemberID=?
                            """;

                    PreparedStatement memberStmt =
                            conn.prepareStatement(updateMember);

                    memberStmt.setInt(1, memberId);

                    memberStmt.executeUpdate();

                    // COMMIT
                    conn.commit();

                    System.out.println(
                            "Loan Processed Successfully");
                }
                else {

                    System.out.println(
                            "Book Not Available");
                }
            }

        } catch (Exception e) {

            try {

                if(conn != null) {

                    // ROLLBACK
                    conn.rollback();

                    System.out.println(
                            "Transaction Rolled Back");
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                if(conn != null) {

                    conn.setAutoCommit(true);

                    conn.close();
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }

    // =========================
    // RETURN BOOK
    // =========================
    public static void returnBook(int loanId) {

        Connection conn = null;

        try {

            conn =
                    ConnectionManager.getConnection();

            conn.setAutoCommit(false);

            // GET BOOK + MEMBER
            String getLoan =
                    """
                    SELECT BookID, MemberID
                    FROM Loans
                    WHERE LoanID=?
                    """;

            PreparedStatement getStmt =
                    conn.prepareStatement(getLoan);

            getStmt.setInt(1, loanId);

            ResultSet rs =
                    getStmt.executeQuery();

            if(rs.next()) {

                int bookId =
                        rs.getInt("BookID");

                int memberId =
                        rs.getInt("MemberID");

                // UPDATE RETURN DATE
                String returnQuery =
                        """
                        UPDATE Loans
                        SET ReturnDate=CURRENT_DATE
                        WHERE LoanID=?
                        """;

                PreparedStatement returnStmt =
                        conn.prepareStatement(returnQuery);

                returnStmt.setInt(1, loanId);

                returnStmt.executeUpdate();

                // MAKE BOOK AVAILABLE
                String updateBook =
                        """
                        UPDATE Books
                        SET Available=true
                        WHERE BookID=?
                        """;

                PreparedStatement bookStmt =
                        conn.prepareStatement(updateBook);

                bookStmt.setInt(1, bookId);

                bookStmt.executeUpdate();

                // DECREASE ACTIVE LOANS
                String updateMember =
                        """
                        UPDATE Members
                        SET ActiveLoans =
                        ActiveLoans - 1
                        WHERE MemberID=?
                        """;

                PreparedStatement memberStmt =
                        conn.prepareStatement(updateMember);

                memberStmt.setInt(1, memberId);

                memberStmt.executeUpdate();

                // COMMIT
                conn.commit();

                System.out.println(
                        "Book Returned Successfully");
            }

        } catch (Exception e) {

            try {

                if(conn != null) {

                    conn.rollback();

                    System.out.println(
                            "Rollback Performed");
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                if(conn != null) {

                    conn.setAutoCommit(true);

                    conn.close();
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }
}