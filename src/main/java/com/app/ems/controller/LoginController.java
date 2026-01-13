package com.app.ems.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class LoginController {
      
	@GetMapping("/login")
	public String login() {
	    return "login"; // This looks for login.html in templates
	}
}
