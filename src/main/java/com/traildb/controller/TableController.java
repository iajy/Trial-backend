package com.traildb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.traildb.entity.Table1;
import com.traildb.repository.TableRepository;

@RestController
@RequestMapping("/")
public class TableController {
	
	@Autowired
	private TableRepository tableRepo;
	
	@PostMapping("/save")
	public ResponseEntity<?> save(@RequestBody Table1 t) {
		
//		Table1 t = new Table1();
//		t.setName("ajayBinu");
		tableRepo.save(t);
		return ResponseEntity.ok("table saved");
		
	}

}
