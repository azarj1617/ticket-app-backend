package com.webapp.java.controllers;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class JdbcTemplateDao {
	@Autowired
	JdbcTemplate jdbcTemplate;
	public List<Customer> selectData(String city, String status) {
		// TODO Auto-generated method stub
		List<Customer> cust= jdbcTemplate.query("select * from customer where city=? and status=?",JdbcTemplateDao::mapRow,city,status);
		
		return cust;
	}
	public String  createJdbcConnection1(Customer customer) {
		 String sql = "INSERT"
		 		+ ""
		 		+ " INTO customer (cus_name, mobile, address, city, pincode) VALUES (?, ?, ?, ?, ?)";

	        jdbcTemplate.update(
	                sql,
	                customer.getCusName(),
	                customer.getMobile(),
	                customer.getAddress(),
	                customer.getCity(),
	                customer.getPincode(),
	                customer.getStatus()
	        );
			        
		return "successfully insert";
	}
	public String jdbcUpdate(Customer customer) {
		String sql = "UPDATE customer SET cus_name = ?, mobile = ?, address = ?, city = ?, pincode = ? WHERE id = ?";

        jdbcTemplate.update(
                sql,
                customer.getCusName(),
                customer.getMobile(),
                customer.getAddress(),
                customer.getCity(),
                customer.getPincode(),
                customer.getId()
        );
		        
	return "Updated Successfully";
	}
	public String jdbcDelete(Customer customer) {
		String sql = "DELETE from customer WHERE id = ?";

        jdbcTemplate.update(
                sql,
                customer.getId()
        );
		        
	return "Deleted Successfully";
	}
	 public static Customer mapRow(ResultSet resultSet, int rowNum) throws SQLException {
	        Customer customer = new Customer();
	        customer.setId(resultSet.getLong("id"));
	        customer.setCusName(resultSet.getString("cus_name"));
	        customer.setMobile(resultSet.getString("mobile"));
	        customer.setAddress(resultSet.getString("address"));
	        customer.setCity(resultSet.getString("city"));
	        customer.setPincode(resultSet.getString("pincode"));
	        customer.setStatus(resultSet.getString("status"));

	        return customer;
	 }
	
	

}
