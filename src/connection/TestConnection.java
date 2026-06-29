package connection;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try {

            Connection conn =
                    ConnectionManager.getConnection();

            if(conn != null) {

                System.out.println(
                        "Database Connected Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}