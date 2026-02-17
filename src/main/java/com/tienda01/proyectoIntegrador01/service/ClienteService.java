package com.tienda01.proyectoIntegrador01.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tienda01.proyectoIntegrador01.model.Cliente;
import com.tienda01.proyectoIntegrador01.repository.ClienteRepository;

@Service
public class ClienteService {
	
	@Autowired
	private ClienteRepository repository;
	
	public List<Cliente> listarTodos() {
		return repository.findAll();
	}
	
	public void guardar(Cliente objcli) {
		repository.save(objcli);
	}
	
	public void eliminar(Integer id) {
		repository.deleteById(id);
	}
	
	public Cliente buscarPorId(Integer id) {
		return repository.findById(id).orElse(null);
	}
}









