package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class Hello_Controller {

	@GetMapping("/")
	public String home()
	{
		return "This is a home page";
	}
	@GetMapping("/cse")
	public String cse()
	{
		return "this is cse department";
		}
	@GetMapping("/myurl")
	public String my() {
		return "this is my personal webpage";
	}

	}

