package com.Fruits;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@GetMapping("/message")
	public String message() {
		return "this is the test message for app";
	}
	
	@GetMapping("/fruits")
	public List<Fruit> fruits(){
		List<Fruit> list=new ArrayList<>();
		
		Fruit f1=new Fruit();
		f1.setName("Apple");
		f1.setColor("Red");
		f1.setTaste("Sweet");
		f1.setDetails("Apple is generally produced in snow areas");
		
		Fruit f2=new Fruit();
		f2.setName("Banana");
		f2.setColor("Yellow");
		f2.setTaste("Sweet");
		f2.setDetails("Banana is a pure fruits.");
		
		Fruit f3=new Fruit();
		f3.setName("Watermelon");
		f3.setColor("Green and white and red from inside");
		f3.setTaste("Normal");
		f3.setDetails("High in water");
		
		
		list.add(f1);
		list.add(f2);
		list.add(f3);
		
		System.out.println(list);
		return list;
	}

}
