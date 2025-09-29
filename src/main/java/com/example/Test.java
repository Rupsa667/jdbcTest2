package com.example;

import com.example.config.Helper;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class Test {
    public static Connection con;

    void describeProduct() throws SQLException {
        con=Helper.makecon();
        DatabaseMetaData db=con.getMetaData();
        IO.println("The product name is "+db.getDatabaseProductName());
        IO.println("The product version is "+db.getDatabaseProductVersion());

    }
    public static void main() {
        IO.println("hello");
        Test t = new Test();
        try {
            t.describeProduct();
        } catch (SQLException e) {
            IO.println("sql exception"+e.getMessage());
        }
        catch (Exception e) {
            IO.println("general exception"+e.getMessage());
        }
    }
}
