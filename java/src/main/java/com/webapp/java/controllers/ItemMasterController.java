package com.webapp.java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webapp.java.controllers.DTOModels.ItemMaster;
import com.webapp.java.controllers.Services.ItemMasterService;


@RestController
@RequestMapping("/api")
public class ItemMasterController {
	@Autowired  
    ItemMasterService itemMasterService;
	
	@GetMapping("/get-all-items")
	public List<ItemMaster> getData() {
	  return itemMasterService.getAllItems();
	}
}
