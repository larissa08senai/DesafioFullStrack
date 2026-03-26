package com.myAppFitness.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myAppFitness.Entities.ClienteEntity;
import com.myAppFitness.Service.ClienteService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/cliente")
public class ClienteController {

	private final ClienteService clienteService;
	
	public ClienteController (ClienteService clienteService) {
		this.clienteService = clienteService;
	}
	
	@GetMapping
	public ResponseEntity<List<ClienteEntity>> getAllCliente(){
		List<ClienteEntity> clienteENtity = clienteService.getAllClienteEntity();
		return ResponseEntity.ok(clienteENtity);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ClienteEntity> getClienteById (@PathVariable Long id){
		ClienteEntity clienteEntity = clienteService.getClienteEntityById(id);
		if (clienteEntity != null) {
			return ResponseEntity.ok(clienteEntity);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	@PostMapping
	public ResponseEntity<ClienteEntity> criarCLiente(@RequestBody ClienteEntity clienteEntity){
		ClienteEntity criarCliente = clienteService.saveClienteEntity(clienteEntity);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarCliente);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ClienteEntity> alteraClienteENtity(@PathVariable Long id, @RequestBody ClienteEntity cliente) {
		ClienteEntity alteraCLiente = clienteService.alterarClienteEntity(id, cliente);
		if (alteraCLiente != null) {
			return ResponseEntity.ok(alteraCLiente);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteClienteEntity (@PathVariable Long id){
		boolean delete =  clienteService.deleteClienteEntity(id);
		if (delete) {
			return ResponseEntity.ok().body("Cliente apagado com Sucesso!");
		} else {
			return ResponseEntity.notFound().build();
		}
	}	
}
