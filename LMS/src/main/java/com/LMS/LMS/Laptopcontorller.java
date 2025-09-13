package com.LMS.LMS;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;




@RestController
public class Laptopcontorller {
	@Autowired
	SessionFactory sf;
	
	@PostMapping("insertlaptopdetails")
	public String insertlaptopdetails(@RequestBody laptop lap) {
		Session ss = sf.openSession();
		Transaction t =ss.beginTransaction();
		ss.save(lap);
		t.commit();
		ss.close();
		return "ids"+lap;
	}
		
		@GetMapping("showlaptopdetail")
		public List<laptop> showlaptopdetail(){
			Session ss=sf.openSession();
			Query query = ss.createQuery("from laptop");
			List<laptop> list = query.list();
			return list;
		
		
		
		
	}

}
