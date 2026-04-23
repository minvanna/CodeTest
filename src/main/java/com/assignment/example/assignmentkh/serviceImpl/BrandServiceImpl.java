package com.assignment.example.assignmentkh.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.assignment.example.assignmentkh.entity.BrandIphone;
import com.assignment.example.assignmentkh.repository.BrandIphonerepository;
import com.assignment.example.assignmentkh.service.BrandService;
@Service
public class BrandServiceImpl implements BrandService{
	@Autowired
	private BrandIphonerepository brandkh;
	@Override
	public BrandIphone create(BrandIphone brand) {
		return brandkh.save(brand);
	}

}
