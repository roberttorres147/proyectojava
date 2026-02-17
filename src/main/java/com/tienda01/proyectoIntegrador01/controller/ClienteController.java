package com.tienda01.proyectoIntegrador01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.tienda01.proyectoIntegrador01.model.Cliente;
import com.tienda01.proyectoIntegrador01.service.ClienteService;

@Controller
public class ClienteController {

	@Autowired
	private ClienteService service;
	
	@GetMapping("/app")
	public String index(Model model) {
	    model.addAttribute("lista", service.listarTodos());
	    model.addAttribute("cliente", new Cliente());
	    return "clientes";
	}
	
	@PostMapping("/guardar")
	public String guardar(@ModelAttribute Cliente cliente) {
		
		service.guardar(cliente);
		
		return "redirect:/app";
	}
	
	@GetMapping("eliminar/{id}")
	public String eliminar(@PathVariable("id") Integer id) {
		
		service.eliminar(id);
		
		return "redirect:/app";
	}
	
	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Integer id, Model model) {
	    model.addAttribute("cliente", service.buscarPorId(id));
	    model.addAttribute("lista", service.listarTodos());
	    return "clientes";
	}
	
}







