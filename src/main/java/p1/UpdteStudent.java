package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


@WebServlet("/UpdteStudent")
public class UpdteStudent extends HttpServlet 
{
	String id=null;
	String name=null;
	String mother=null;

	String address=null;
	String father=null;
	ResultSet res=null;
	PreparedStatement pstmt=null;
	Connection con=null;
	String url="jdbc:mysql://localhost:3306/school";
	String userid="root";
	String password="system";
	
	public void init()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load success");
		}
		catch(Exception e)
		{
			System.out.println("Driver load failed");
		}
		
		try
		{
			con=DriverManager.getConnection(url,userid,password);
			System.out.println("Connection success");
		}
		catch(Exception e)
		{
			System.out.println("Connection failed");
		}
		
	}
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		try
		{
			
			id=request.getParameter("student_id");
			name=request.getParameter("student_name");
			address=request.getParameter("student_address");
			mother=request.getParameter("student_mother");
			father=request.getParameter("student_father");
			
			pstmt=con.prepareStatement("UPDATE student SET name=?,father_name=?,mother_name=?, address=? WHERE id=?");
			
			
			pstmt.setString(1,name);
			pstmt.setString(2,father);
			pstmt.setString(3,mother);
			pstmt.setString(4,address);
			pstmt.setString(5,id);
		
			int row=pstmt.executeUpdate();
				
			response.sendRedirect("success.html");
		}
		catch(Exception e)
		{
			response.sendRedirect("fail.html");
		}
	}
}
	