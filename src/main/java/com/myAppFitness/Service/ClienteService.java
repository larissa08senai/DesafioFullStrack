package com.myAppFitness.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.myAppFitness.Entities.ClienteEntity;
import com.myAppFitness.Repository.ClienteRepository;

@Service
public class ClienteService {
	
	private final ClienteRepository clienteRepository;
	
	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	public ClienteEntity saveClienteEntity (ClienteEntity clienteEntity) {
		return clienteRepository.save(clienteEntity);
	}
	
	public ClienteEntity getClienteEntityById(Long id) {
		return clienteRepository.findById(id).orElse(null);
	}
	
	public List<ClienteEntity> getAllClienteEntity(){
		return clienteRepository.findAll();
	}
	
	public ClienteEntity alterarClienteEntity(Long id, ClienteEntity alteraCliente) {
		Optional<ClienteEntity> existeCliente = clienteRepository.findById(id);
		if (existeCliente.isPresent()) {
			alteraCliente.setId(id);
			return clienteRepository.save(alteraCliente);
		} else {
			return null;
		}
	}
	
	public boolean deleteClienteEntity(Long id) {
		Optional<ClienteEntity> existeCliente = clienteRepository.findById(id);
		if (existeCliente.isPresent()) {
			clienteRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
	

}
