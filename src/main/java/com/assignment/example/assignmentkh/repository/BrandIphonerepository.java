package com.assignment.example.assignmentkh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.assignment.example.assignmentkh.entity.BrandIphone;
@Repository
public interface BrandIphonerepository extends JpaRepository<BrandIphone, Long>{

}
