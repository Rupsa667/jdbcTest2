package com.example;

import com.example.config.Helper;

import java.sql.*;

public class SelectOperation_Better {
    //generate forward only resultset
    void talk() throws SQLException {
        try(Connection con= Helper.makecon()){
            Statement st=con.createStatement();//it will create forward only resultset
            ResultSet rs=st.executeQuery("select ename,sal,job from emp");
            while(rs.next()){
                IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));
            }
        }
        }
    //generate both wy scrollable resultset
    void talk_dynamic() throws SQLException {
        try(Connection con= Helper.makecon()){
            Statement st=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
            ResultSet rs=st.executeQuery("select ename,sal,job from emp");
            IO.println("forward direction");
            while(rs.next()){
                IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));
            }
            IO.println("-".repeat(20));
            IO.println("reverse direction");
            while(rs.previous()){
                IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));
            }
            IO.println("-".repeat(20));
            int recNo=Integer.parseInt(IO.readln("Enter no"));
            rs.absolute(recNo);
            IO.println("required"+recNo+"data");
            IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));
            IO.println("-".repeat(20));
            rs.relative(-2);
            IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));

        }
    }
    void talk_selective() throws SQLException {
        try(Connection con= Helper.makecon()){
            //pre compile sql
            PreparedStatement ps=con.prepareStatement("select ename,sal,job from emp where deptno=? and job=?");
            IO.println("----running for dept 30");
            ps.setInt(1,30);
            ps.setString(2,"SALESMAN");
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));
            }
            IO.println("----running for dept 20");
            ps.setInt(1,30);
            ps.setString(2,"SALESMAN");
            rs=ps.executeQuery();
            while(rs.next()){
                IO.println(rs.getString("ename")+" "+rs.getString("sal")+" "+rs.getString("job"));
            }
        }
    }
    public static void main()  {
        SelectOperation_Better so = new SelectOperation_Better();
        try {
            //so.talk();
            //so.talk_dynamic();
              so.talk_selective();
        } catch (SQLException e) {
            IO.println("sql exception"+e.getMessage());
        }
        catch (Exception e) {
            IO.println("general exception"+e.getMessage());
        }
    }
}
