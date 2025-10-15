package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.OrdenCompra;
import com.example.demo.repository.OrdenCompraRepository;

@Service
public class OrdenCompraService {

		@Autowired 
		private OrdenCompraRepository ordenCompraRepository;
		
		public List<OrdenCompra> getAll() {
			return ordenCompraRepository.findAll();
		}
		
		public void save(OrdenCompra orden) {
		    ordenCompraRepository.save(orden);
		}
		
		public OrdenCompra getOne(Integer id) {
			return ordenCompraRepository.findById(id).orElseThrow();
		}
		
		
}
