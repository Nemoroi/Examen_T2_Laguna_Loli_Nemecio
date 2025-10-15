package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Proveedor;
import com.example.demo.repository.ProveedorRepository;

@Service
public class ProveedorService {

		@Autowired 
		private	ProveedorRepository proveedorRepository;
		
		public List<Proveedor> getAll() {
			return proveedorRepository.findAll();
		}
}
