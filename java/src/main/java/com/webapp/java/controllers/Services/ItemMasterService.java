package com.webapp.java.controllers.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webapp.java.controllers.JdbcTemplateDao;
import com.webapp.java.controllers.DAOModel.ItemMasterDao;
import com.webapp.java.controllers.DTOModels.ItemMaster;

@Service

public class ItemMasterService {
	@Autowired
	ItemMasterDao itemDao;

	public List<ItemMaster> getAllItems() {
		
		return itemDao.getItemsList();
	}
	
//	public String createJdbcConnection1(Customer cus) {
//		
//		return jdbcTemplateDao.createJdbcConnection1(cus);
//	}
//
//	public String updDate(Customer cus) {
//		return jdbcTemplateDao.jdbcUpdate(cus);
//	}
//
//	public String delData(Customer cus) {
//		return jdbcTemplateDao.jdbcDelete(cus);
//	}
		
}
