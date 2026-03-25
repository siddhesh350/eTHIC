package com.ethic.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.ethic.controller.config.AppConfig;

import javax.sql.DataSource;
import com.ethic.controller.model.Account;
import com.ethic.controller.service.AccountService;


@Controller
public class AccountControlle1 {

    private final DataSource dataSource;

    private final AppConfig appConfig;
	
	@Autowired
	AccountService service;

    AccountControlle1(AppConfig appConfig, DataSource dataSource) {
        this.appConfig = appConfig;
        this.dataSource = dataSource;
    }

	@RequestMapping("/home")
    public String home(Model model) {
		
		System.out.println("Request is comming in the controller");

	   model.addAttribute("msg","Hello Spring MVC Maven");

	return "home";

	}
	
	@RequestMapping("/accountbalance")
	public String accountBalance() {
		
		System.out.println("Request is comming in the accountBalance");
		return "balance";
	}
	
	@RequestMapping("/insertData")
	public String insertStudent() {
		System.out.println("The Request is comming in the insert data ");
		service.insertData();
		System.out.println("after calling service layer");
		return "Done";
		
	}
	
	@GetMapping("/fetchData")
	public String fetchData(Model model) {
		System.out.println("The request is comming the controller");
		
		Account acc = service.fetchData();
		System.out.println(acc);
		
		System.out.println("after calling service layer");
		
		model.addAttribute("userObj", acc);
		return "fetch";
	}
	
	@PutMapping("/updateAccount")
	public String updateAccount(@RequestBody Account acc) {
		System.out.println("Update controller Started ..");
		System.out.println(acc);
		return "Done";
	}
	
	


}
