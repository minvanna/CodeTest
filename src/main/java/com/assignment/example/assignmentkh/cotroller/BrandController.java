package com.assignment.example.assignmentkh.cotroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assignment.example.assignmentkh.DTO.BrandDTO;
import com.assignment.example.assignmentkh.entity.BrandIphone;
import com.assignment.example.assignmentkh.mapper.Mapper;
import com.assignment.example.assignmentkh.service.BrandService;

@RestController
@RequestMapping("/brands")
public class BrandController {
	@Autowired
	private BrandService brandservice;
	@PostMapping
	public ResponseEntity<?> create(@RequestBody BrandDTO dto){
		BrandIphone brand = Mapper.toEntity(dto);
		brandservice.create(brand);
		return ResponseEntity.ok(brand);
		
	}
}
