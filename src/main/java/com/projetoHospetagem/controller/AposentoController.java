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

import com.projetoHospetagem.entity.Aposento;
import com.projetoHospetagem.service.AposentoService;

@RestController
@RequestMapping("/aposento")
public class AposentoController {

	@Autowired
	private AposentoService aposentoService;

	public AposentoController(AposentoService aposentoService) {
		this.aposentoService = aposentoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Aposento> buscarAposentoId(@PathVariable Long id) {
		Aposento aposento = aposentoService.buscarAposentosPorId(id);
		if (aposento != null) {
			return ResponseEntity.ok(aposento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Aposento>> buscarTodosAposento() {
		List<Aposento> aposentos = aposentoService.buscarTodosAposentos();
		return ResponseEntity.ok(aposentos);
	}

	@PostMapping("/")
	public ResponseEntity<Aposento> salvaAposento(@RequestBody Aposento aposento) {
		Aposento saveAposento = aposentoService.salvarAposentos(aposento);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveAposento);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Aposento> alteraAposento(@PathVariable Long id, @RequestBody Aposento aposento) {
		Aposento atualizaAposento = aposentoService.atualizarAposento(id, aposento);
		if (atualizaAposento != null) {
			return ResponseEntity.ok(atualizaAposento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagaAposento(@PathVariable Long id) {
		boolean apagado = aposentoService.apagarAposento(id);
		if (apagado) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
