package com.visitor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.visitor.db.DBConnection;
import com.visitor.model.Visitor;

public class VisitorDAO {
	 public void addVisitor(Visitor visitor) {

	        String query = "INSERT INTO visitors (name, purpose) VALUES (?, ?)";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(query)) {

	            ps.setString(1, visitor.getName());
	            ps.setString(2, visitor.getPurpose());

	            ps.executeUpdate();
	            System.out.println("Visitor Added Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
}
