package com;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class StudentController {
	
	@Autowired
	EntityManager entityManager;
	
	@RequestMapping("/a")
	public String getHi() {
		return "register.jsp";
	}
	
	// @RequestParam is used instead of getParameter in servlet which is used to get the input from the url
	// @RequestMapping("/b")
	
	// @PostMapping is used to hide the data in the url
	@PostMapping("/b")
	public String register(@RequestParam("name") String name, @RequestParam("email") String email) {
		System.out.println(name);
		System.out.println(email);
		return "hi.jsp";
	}
	
	@PostMapping("/create")
	public String createStudent(@ModelAttribute Student s) {
		EntityTransaction et = entityManager.getTransaction();
		et.begin();
		entityManager.persist(s);
		et.commit();
		return "hi.jsp";
	}
	
	@GetMapping("/get")
	public ModelAndView get() {
//		String data = "hello";
		ModelAndView mav = new ModelAndView("view.jsp");
		EntityTransaction et = entityManager.getTransaction();
		et.begin();
		String sql = "select s from Student s";
		Query query = entityManager.createQuery(sql);
		List<Student> li = query.getResultList();
		mav.addObject("student",li);
		et.commit();
		
		return mav;
	}
	
}
