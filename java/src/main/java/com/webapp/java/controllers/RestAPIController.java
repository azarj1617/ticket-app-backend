package com.webapp.java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RestAPIController {
	@Autowired  
    JdbcTemplateService jdbcService;
	@GetMapping("/hello/{name}")
	public String hello(@PathVariable String name) {
		return "Welcome "+name;
	}
	@GetMapping("/get-data")
	public List<Customer> getData(@RequestParam String city, String status) {
	  return jdbcService.selectData(city,status);
	}
	@GetMapping("/add-data")
	public String addData(@RequestBody Customer cus) {
	  return jdbcService.createJdbcConnection1(cus);
	}
	@PostMapping("/update-data")
	public String updData(@RequestBody Customer cus) {
	  return jdbcService.updDate(cus);
	}
	@PostMapping("/del-data")
	public String delData(@RequestBody Customer cus) {
	  return jdbcService.delData(cus);
	}
}
