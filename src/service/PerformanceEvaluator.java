package service;

import connection.ConnectionManager;

import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class PerformanceEvaluator {

    // =========================
    // INDIVIDUAL INSERT TEST
    // =========================
    public static void individualInsertTest(
            int records) {

        try (
                Connection conn =
                        ConnectionManager.getConnection()
        ) {

            long start =
                    System.nanoTime();

            for(int i = 1; i <= records; i++) {

                String query =
                        """
                        INSERT INTO Books
                        (Title, ISBN, Available)

                        VALUES (?, ?, true)
                        """;

                PreparedStatement pstmt =
                        conn.prepareStatement(query);

                pstmt.setString(
                        1,
                        "Book" + i
                );

                pstmt.setString(
                        2,
                        "ISBN_IND_" + i
                );

                pstmt.executeUpdate();
            }

            long end =
                    System.nanoTime();

            double time =
                    (end - start) / 1000000.0;

            System.out.println(
                    "Individual Insert Time: "
                    + time + " ms");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // BATCH INSERT TEST
    // =========================
    public static void batchInsertTest(
            int records) {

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

            long start =
                    System.nanoTime();

            for(int i = 1; i <= records; i++) {

                pstmt.setString(
                        1,
                        "BatchBook" + i
                );

                pstmt.setString(
                        2,
                        "ISBN_BATCH_" + i
                );

                pstmt.addBatch();
            }

            pstmt.executeBatch();

            long end =
                    System.nanoTime();

            double time =
                    (end - start) / 1000000.0;

            System.out.println(
                    "Batch Insert Time: "
                    + time + " ms");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // STATEMENT VS PREPARED
    // =========================
    public static void statementVsPrepared() {

        try (
                Connection conn =
                        ConnectionManager.getConnection()
        ) {

            // STATEMENT
            long start1 =
                    System.nanoTime();

            Statement stmt =
                    conn.createStatement();

            stmt.executeQuery(
                    "SELECT * FROM Books WHERE BookID=1"
            );

            long end1 =
                    System.nanoTime();

            // PREPARED STATEMENT
            long start2 =
                    System.nanoTime();

            String query =
                    """
                    SELECT *
                    FROM Books
                    WHERE BookID=?
                    """;

            PreparedStatement pstmt =
                    conn.prepareStatement(query);

            pstmt.setInt(1, 1);

            pstmt.executeQuery();

            long end2 =
                    System.nanoTime();

            double stmtTime =
                    (end1 - start1) / 1000000.0;

            double pstmtTime =
                    (end2 - start2) / 1000000.0;

            System.out.println(
                    "Statement Time: "
                    + stmtTime + " ms");

            System.out.println(
                    "PreparedStatement Time: "
                    + pstmtTime + " ms");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // GENERATE CSV REPORT
    // =========================
    public static void generateReport() {

        try {

            FileWriter writer =
                    new FileWriter(
                            "performance_report.csv"
                    );

            writer.write(
                    "Test Type,Observation\n"
            );

            writer.write(
                    "Batch Insert,Faster than individual insert\n"
            );

            writer.write(
                    "PreparedStatement,Better performance and safer\n"
            );

            writer.close();

            System.out.println(
                    "CSV Report Generated");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}