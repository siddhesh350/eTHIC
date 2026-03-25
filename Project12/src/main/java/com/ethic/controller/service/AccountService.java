package com.ethic.controller.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ethic.controller.AccountControlle1;
import com.ethic.controller.mapper.AccountMapper;
import com.ethic.controller.model.Account;

@Service
public class AccountService {

    
	
	@Autowired
	AccountMapper mapper;

    

	public void insertData() {
	  System.out.println("The request is in service layer");
	  Account account = new Account();
	  account.setAcc_no(123457);
	  account.setBalance(90000);
	  account.setName("Siddhesh");
	  
	 mapper.insertAccount(account);
	}

	public Account fetchData() {
		
		System.out.println("The request is comming in the service layer");
		Account data = mapper.fetchData(123457);
		
		System.out.println("Data fetch succesfully");
		
//		data.setBalance(50000);
//		data.setName("Mahesh");
		
		//mapper.insertAccount(data);
		return data;
		
	}
}
