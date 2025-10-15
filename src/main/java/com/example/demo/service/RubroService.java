package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Rubro;
import com.example.demo.repository.RubroRepository;

@Service
public class RubroService {

	@Autowired
	private RubroRepository rubroRepository;
	
	public List<Rubro>listadorubro() {
		return rubroRepository.findAll();
	}
}
