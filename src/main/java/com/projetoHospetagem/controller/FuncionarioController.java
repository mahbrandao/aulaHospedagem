package com.projetoHospetagem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoHospetagem.entity.Funcionario;
import com.projetoHospetagem.service.FuncionarioService;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {

	@Autowired
	private FuncionarioService funcionarioService;

	public FuncionarioController(FuncionarioService funcionarioService) {
		this.funcionarioService = funcionarioService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Funcionario> buscarFuncionarioId(@PathVariable Long id) {
		Funcionario funcionario = funcionarioService.buscarFuncionariosPorId(id);
		if (funcionario != null) {
			return ResponseEntity.ok(funcionario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Funcionario>> buscarTodosFuncionario() {
		List<Funcionario> funcionarios = funcionarioService.buscarTodosFuncionarios();
		return ResponseEntity.ok(funcionarios);
	}

	@PostMapping("/")
	public ResponseEntity<Funcionario> salvaFuncionario(@RequestBody Funcionario funcionario) {
		Funcionario saveFuncionario = funcionarioService.salvarFuncionarios(funcionario);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveFuncionario);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Funcionario> alteraFuncionario(@PathVariable Long id, @RequestBody Funcionario funcionario) {
		Funcionario atualizaFuncionario = funcionarioService.atualizarFuncionario(id, funcionario);
		if (atualizaFuncionario != null) {
			return ResponseEntity.ok(atualizaFuncionario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagaFuncionario(@PathVariable Long id) {
		boolean apagado = funcionarioService.apagarFuncionario(id);
		if (apagado) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
