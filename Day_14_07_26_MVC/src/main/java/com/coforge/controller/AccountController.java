package com.coforge.controller;

import java.util.ArrayList;

import java.util.List;

import org.eclipse.tags.shaded.org.apache.bcel.generic.NEW;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.coforge.entities.Account;

import jakarta.annotation.PostConstruct;

@Controller
//@ResponseBody


public class AccountController {
	
	
	private static  final ArrayList<Account> accountList = new ArrayList<>();
	
	
	@PostConstruct
	public void init() {
		
		
		
				accountList.add(new Account(1001001001L, "State Bank of India", "Delhi", 55000.00));
				accountList.add(new Account(1001001002L, "HDFC Bank", "Mumbai", 78500.50));
				accountList.add(new Account(1001001003L, "ICICI Bank", "Bengaluru", 120000.00));
				accountList.add(new Account(1001001004L, "Punjab National Bank", "Lucknow", 45000.75));
				accountList.add(new Account(1001001005L, "Axis Bank", "Pune", 98000.25));
				accountList.add(new Account(1001001006L, "Bank of Baroda", "Jaipur", 67000.00));
				accountList.add(new Account(1001001007L, "Canara Bank", "Chennai", 81000.90));
				accountList.add(new Account(1001001008L, "Union Bank of India", "Hyderabad", 39000.40));
				accountList.add(new Account(1001001009L, "Kotak Mahindra Bank", "Kolkata", 150000.00));
				accountList.add(new Account(1001001010L, "Indian Bank", "Bhopal", 61000.60));
		
	}
	@RequestMapping("/account")
	public	ModelAndView getAllAccounts(Model model){
		
		ModelAndView  mv = new ModelAndView();
		
//		ArrayList<Account> accountList = new ArrayList<>();
//
//		accountList.add(new Account(1001001001L, "State Bank of India", "Delhi", 55000.00));
//		accountList.add(new Account(1001001002L, "HDFC Bank", "Mumbai", 78500.50));
//		accountList.add(new Account(1001001003L, "ICICI Bank", "Bengaluru", 120000.00));
//		accountList.add(new Account(1001001004L, "Punjab National Bank", "Lucknow", 45000.75));
//		accountList.add(new Account(1001001005L, "Axis Bank", "Pune", 98000.25));
//		accountList.add(new Account(1001001006L, "Bank of Baroda", "Jaipur", 67000.00));
//		accountList.add(new Account(1001001007L, "Canara Bank", "Chennai", 81000.90));
//		accountList.add(new Account(1001001008L, "Union Bank of India", "Hyderabad", 39000.40));
//		accountList.add(new Account(1001001009L, "Kotak Mahindra Bank", "Kolkata", 150000.00));
//		accountList.add(new Account(1001001010L, "Indian Bank", "Bhopal", 61000.60));
		
		
		mv.addObject("accountList",accountList);
		mv.setViewName("list");
		
		
		return mv;
	}
	
	@RequestMapping(value="/account/add")
	public String addAccountForm(Model model) {
		model.addAttribute("account",new Account());
		return "add-account";
		
	}
	@RequestMapping(value="/account/create",method = RequestMethod.POST)
	public String createAccount(@ModelAttribute Account account, Model model) {
		
		accountList.add(account);
		
		return "redirect:/account" ;
	}
	
	@RequestMapping("/account/update/{accNo}")
	public String updateAccountForm(@PathVariable("accNo") long accNo, Model model) {
		
		 Account acc = null;
		 for(Account account : accountList) {
			 if(account.getAccNo()==accNo) {
				 acc=account;
			 }
		 }
		 model.addAttribute("account",acc);
		 return "update-account"; 
	}
	
	@RequestMapping(value = "/account/modify",method = RequestMethod.POST)
	public String updateAccount(@ModelAttribute("account") Account account) {
		
		for(Account acc:accountList) {
			if(acc.getAccNo()==account.getAccNo()) {

				acc.setBankName(account.getBankName());
				acc.setAddress(account.getAddress());
				acc.setBalance(account.getBalance());
				break;
				
			}
		}
		return "redirect:/account";
	}
		
	
	@RequestMapping("/account/info/{accNo}")
	public String accountInfo(@PathVariable("accNo") long accNo, Model model) {

	    Account acc = null;

	    for (Account account : accountList) {
	        if (account.getAccNo() == accNo) {
	            acc = account;
	            break;
	        }
	    }

	    model.addAttribute("account", acc);

	    return "account-info";
	}
	
	
	@RequestMapping("/account/delete/{accNo}")
	public String deleteAccount(@PathVariable("accNo") long accNo) {

	    Account acc = null;

	    for (Account account : accountList) {
	        if (account.getAccNo() == accNo) {
	            acc = account;
	            break;
	        }
	    }

	    if (acc != null) {
	        accountList.remove(acc);
	    }

	    return "redirect:/account";
	}
}


















