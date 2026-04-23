package com.assignment.example.assignmentkh.mapper;



import com.assignment.example.assignmentkh.DTO.BrandDTO;
import com.assignment.example.assignmentkh.entity.BrandIphone;


import lombok.Data;

@Data
public class Mapper {
	public static BrandIphone toEntity(BrandDTO dto) {
		BrandIphone brand = new BrandIphone();
		brand.setId(dto.getId());
		brand.setName(dto.getName());
		brand.setPrice(dto.getPrice());
		return brand;
		
	}
}
