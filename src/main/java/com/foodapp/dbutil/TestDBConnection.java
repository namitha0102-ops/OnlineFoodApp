package com.foodapp.dbutil;
import java.sql.Connection;

public class TestDBConnection {
	public static void main(String[] args) {

        // Call the DBConnection class
        Connection connection = DBConnection.getConnection();

        /*
         * If the connection is not null,
         * it means the database is connected.
         */
        if (connection != null) {

            System.out.println("Connection Test Successful!");

            try {

                // Close the connection after testing
                connection.close();

                System.out.println("Connection Closed Successfully!");

            } catch (Exception e) {

                e.printStackTrace();
            }

        } else {

            System.out.println("Connection Test Failed!");

        }
    }

}
