package com.example.ExampleRestController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExampleController {
	@GetMapping("/s71")
public String display()
{
	return "welcome to spring Boot Application";
}
}
