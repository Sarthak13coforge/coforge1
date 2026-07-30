package com.coforge.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody

public class HelloController {

		@RequestMapping("/hello")
	public String sayHello() {
		return "Hello....yehhhh";
	}
		
		@RequestMapping("/name")
	public String printName() {
		return "My Name is God.....Yehhhhhh";
	}
	
		@RequestMapping("/welcome")
	public String welcome() {
		return "welcome buddyyyy!!!";
	}
	
}
