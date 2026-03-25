package com.ethic.controller.mapper;

import com.ethic.controller.model.Account;

public interface AccountMapper {

	 void insertAccount(Account account);
	 
	 Account fetchData(int n);
}
