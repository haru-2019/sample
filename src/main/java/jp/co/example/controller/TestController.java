package jp.co.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import jp.co.example.form.TestForm;

@Controller
public class TestController {
	
	@RequestMapping("/test")
	public String index(@ModelAttribute("test") TestForm testForm, Model model) {
		
		model.addAttribute("msg", "Hello MVC!!!");
		
		return "index_mvc";
	}
	
	@RequestMapping(value="/result", method=RequestMethod.POST)
	public String post(@ModelAttribute("test") TestForm testForm, Model model){
		
		
		model.addAttribute("msg", testForm.getText() + " !!!!!!");
		
		return "index_mvc";
	}
	
}