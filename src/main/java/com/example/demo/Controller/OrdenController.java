package com.example.demo.Controller;
import com.example.demo.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.OrdenCompra;
import com.example.demo.service.OrdenCompraService;


import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.demo.util.Alert;


@Controller
@RequestMapping("orden")
public class OrdenController {

	@Autowired
    private ProveedorService proveedorService;
	

    @Autowired
    private OrdenCompraService ordenCompraService;



    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("ordenes", ordenCompraService.getAll());
        return "Ordenes/listado";
    }
    
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("orden", new OrdenCompra());
        model.addAttribute("proveedores", proveedorService.getAll());
        return "Ordenes/nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute OrdenCompra orden, Model model, RedirectAttributes flash) {
    	
    	
       
        
		var response =  ordenCompraService.save(orden);
		
		if (!response.success) {
			model.addAttribute("alert", Alert.sweetAlertError(response.mensaje));
	        model.addAttribute("proveedores", proveedorService.getAll());
			return "Ordenes/nuevo";
		}

	    flash.addFlashAttribute("toast", Alert.sweetToast(response.mensaje, "success", 5000));
        return "redirect:/orden/listar";
    }

	@GetMapping("edicion/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("proveedores", proveedorService.getAll());
        model.addAttribute("orden", ordenCompraService.getOne(id));
        return "Ordenes/edicion";
    }
	
	@PostMapping("/actualizar")
	public String actualizar(@ModelAttribute OrdenCompra orden, Model model, RedirectAttributes flash) {
	    
	    
		var response = ordenCompraService.update(orden);
		
		if (!response.success) {
			model.addAttribute("alert", Alert.sweetAlertError(response.mensaje));
	        model.addAttribute("proveedores", proveedorService.getAll());
			return "Ordenes/nuevo";
		}
	    flash.addFlashAttribute("toast", Alert.sweetToast(response.mensaje, "success", 5000));
	    return "redirect:/orden/listar";
	}
    
}
