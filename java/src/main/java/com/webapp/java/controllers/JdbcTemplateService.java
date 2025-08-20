package com.webapp.java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class JdbcTemplateService {
	@Autowired
	JdbcTemplateDao jdbcTemplateDao;

	public List<Customer> selectData(String city,String status) {
		
		return jdbcTemplateDao.selectData(city,status);
	}
	
	public String createJdbcConnection1(Customer cus) {
		
		return jdbcTemplateDao.createJdbcConnection1(cus);
	}

	public String updDate(Customer cus) {
		return jdbcTemplateDao.jdbcUpdate(cus);
	}

	public String delData(Customer cus) {
		return jdbcTemplateDao.jdbcDelete(cus);
	}
		
}
