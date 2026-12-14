package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    static void main() {
//        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//        // to see how IntelliJ IDEA suggests fixing it.
//        IO.println(String.format("Hello and welcome!"));
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            IO.println("i = " + i);
//        }
//    }
//}

import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {
        /*
        * import package
        * load and register
        * create connection
        * create statement
        * process the results
        * close
        * */

//        String url = "jdbc:postgresql://localhost:5432/demo";
//        String uname = "postgres";
//        String pass = "0000";
//        String sql = "select sname from student where sid = 3";
//
//        Class.forName("org.postgresql.Driver");
//
//        Connection con = DriverManager.getConnection(url,uname,pass);
//
//        if(con != null){
//            System.out.println("Connected successfully!");
//        }
//
//        Statement st = con.createStatement();
//        ResultSet rs = st.executeQuery(sql);
//        System.out.println(rs.next());
//
////        rs.next();
//
//        String name = rs.getString("sname");
//        System.out.println("Name of a students is " + name);
//
//        con.close();
//        System.out.println("Connection Closed");


        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "0000";
        String sql = "select * from student";


        Class.forName("org.postgresql.Driver");

        Connection con = DriverManager.getConnection(url, uname, pass);

        if(con != null){
            System.out.println("Connected successfully!");
        }

        // Read
//        Statement st = con.createStatement();
//        ResultSet rs = st.executeQuery("select * from student");      // execute query
//        System.out.println(rs.next());
//
//        while(rs.next()){
//            System.out.print(rs.getInt(1)+ " - ");
//            System.out.print(rs.getString(2)+ " - ");
//            System.out.println(rs.getInt(3));
//        }

//        Statement st = con.createStatement();

// 1
//        boolean status = st.execute("update student set sname='Max' where sid = 2"); // update
// 2
//        boolean status = st.execute("delete from student where sid = 2"); // delete
// 3
//        int sid = 101;
//        String sname = "Max";
//        int marks = 48;
//        boolean status = st.execute("insert into student values (" + sid + ", '" + sname + "' , " + marks + ")"); // insert
//        System.out.println(status);

        int sid = 101;
        String sname = "Max";
        int marks = 48;

        sql = "insert into student values (?, ?, ?)";

        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1, sid);
        st.setString(2, sname);
        st.setInt(3, marks);

        con.close();
        System.out.println("Connection Closed");

    }
}