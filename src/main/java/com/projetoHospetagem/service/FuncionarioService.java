package com.projetoHospetagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoHospetagem.entity.Funcionario;
import com.projetoHospetagem.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

	final private FuncionarioRepository funcionarioRepository;

	public FuncionarioService(FuncionarioRepository funcionarioRepository) {
		this.funcionarioRepository = funcionarioRepository;
	}

	public List<Funcionario> buscarTodosFuncionarios() {
		return funcionarioRepository.findAll();
	}

	public Funcionario buscarFuncionariosPorId(Long id) {
		Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
		return funcionario.orElse(null);
	}

	public Funcionario salvarFuncionarios(Funcionario atFuncionario) {
		return funcionarioRepository.save(atFuncionario);
	}

	public Funcionario atualizarFuncionario(Long id, Funcionario atFuncionario) {
		Optional<Funcionario> exeFuncionario = funcionarioRepository.findById(id);
		if (exeFuncionario.isPresent()) {
			atFuncionario.setId(id);
			return funcionarioRepository.save(atFuncionario);
		} else {
			return null;
		}
	}

	public Boolean apagarFuncionario(Long id) {
		Optional<Funcionario> exeFuncionario = funcionarioRepository.findById(id);
		if (exeFuncionario.isPresent()) {
			funcionarioRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
