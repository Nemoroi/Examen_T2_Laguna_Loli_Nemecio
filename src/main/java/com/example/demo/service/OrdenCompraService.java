package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ResultadoResponse;
import com.example.demo.model.OrdenCompra;
import com.example.demo.repository.OrdenCompraRepository;

@Service
public class OrdenCompraService {

		@Autowired 
		private OrdenCompraRepository ordenCompraRepository;
		
		public List<OrdenCompra> getAll() {
			return ordenCompraRepository.findAllByOrderByNroOrdenDesc();
		}
		
	    public ResultadoResponse save(OrdenCompra orden) {
	        try {
	            OrdenCompra ordenRegistrada = ordenCompraRepository.save(orden);
	            String mensaje = "Orden de compra nro. " + ordenRegistrada.getNroOrden() + " registrada";
	            return new ResultadoResponse(true, mensaje);
	        } catch (Exception e) {
	            e.printStackTrace();
	            return new ResultadoResponse(false, "Error en OrdenCompraService: " + e.getMessage());
	        }
	    }
		
		public OrdenCompra getOne(Integer id) {
			return ordenCompraRepository.findById(id).orElseThrow();
		}
		
		public ResultadoResponse update(OrdenCompra orden) {
	        try {
	            OrdenCompra ordenActualizada = ordenCompraRepository.save(orden);
	            String mensaje = "Orden de compra nro. " + ordenActualizada.getNroOrden() + " Actualizada";

	            return new ResultadoResponse(true, mensaje);
	        } catch (Exception e) {
	        	e.printStackTrace();
	            return new ResultadoResponse(false, "Error en OrdenCompraService: " + e.getMessage());
	        }
	    }
}