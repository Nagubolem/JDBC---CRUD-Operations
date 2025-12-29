package com.cg;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDao {
	public void insertStudent(int id,String name,String branch,int mob_num) throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String query="INSERT INTO STUDENT(ID,NAME,BRANCH,MOB_NUM) VALUES(?,?,?,?)";
		PreparedStatement ps=conn.prepareStatement(query);
		ps.setInt(1,id);
		ps.setString(2, name);
		ps.setString(3,branch );
		ps.setInt(4, mob_num);
		
		int rows=ps.executeUpdate();
		System.out.println("No of rows inserted is "+rows);
		System.out.println("Data has been isnerted successfully///...");
		conn.close();
		
		
	}
	public void UpadteStudent(int id,String name,String branch,int mob_num) throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String query="UPDATE STUDENT SET NAME=?,BRANCH=?,MOB_NUM=? WHERE ID=?";
		PreparedStatement ps=conn.prepareStatement(query);
	
		ps.setString(1, name);
		ps.setString(2,branch );
		ps.setInt(3, mob_num);
		ps.setInt(4,id);
		
		int rows=ps.executeUpdate();
		System.out.println("No of rows Udatepd is "+rows);
		System.out.println("Data has been updated successfully///...");
		conn.close();
		
		
	}
	public void deleteStudent(int id) throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String query="DELETE FROM STUDENT WHERE ID=?";
		PreparedStatement ps=conn.prepareStatement(query);
	
		
		ps.setInt(1,id);
		
		int rows=ps.executeUpdate();
		System.out.println("No of rows DELETED is "+rows);
		System.out.println("Data has been DELETED successfully///...");
		conn.close();
		
		
	}
	public void fetchStudent() throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String query="SELECT * FROM STUDENT";
		PreparedStatement ps=conn.prepareStatement(query);
		ResultSet rs=ps.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println(rs.getInt(4));
			System.out.println("______________");
		}
		conn.close();
		
		
	}
}
