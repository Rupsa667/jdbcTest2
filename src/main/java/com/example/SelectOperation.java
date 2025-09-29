package com.example;

import com.example.config.Helper;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectOperation {
    public static Connection con;

    void talk() throws SQLException {
        con= Helper.makecon();
        Statement st=con.createStatement();//it will create forward only resultset
        ResultSet rs=st.executeQuery("select ename,sal,job from emp");
        while(rs.next()){
            IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));
        }
    }
    public static void main()  {
        SelectOperation so = new SelectOperation();
        try {
            so.talk();
        } catch (SQLException e) {
            IO.println("sql exception"+e.getMessage());
        }
        catch (Exception e) {
            IO.println("general exception"+e.getMessage());
        }
        finally {
            try {
                con.close();
            } catch (SQLException e) {
                IO.println("the connection close problem"+e.getMessage());
            }
        }

    }
}
