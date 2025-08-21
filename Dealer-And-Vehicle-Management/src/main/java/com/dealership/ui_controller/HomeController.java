package com.dealership.ui_controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/home_page")
	public String displayHomePage() {
		return "home";
	}

}
