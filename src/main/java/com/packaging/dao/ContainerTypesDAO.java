package com.packaging.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.protocol.Resultset;
import com.packaging.model.ContainerType;
import com.packaging.util.DBConnection;

public class ContainerTypesDAO {

	public ContainerType getContainerTypeById(int id) {

	    ContainerType type = null;

	    String sql = "SELECT * FROM container_types WHERE container_type_id = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            type = new ContainerType();

	            type.setContainerTypeId(rs.getInt("container_type_id"));
	            type.setTypeName(rs.getString("type_name"));
	            type.setDepositPerUnit(rs.getDouble("deposit_per_unit"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return type;
	}
	
}
