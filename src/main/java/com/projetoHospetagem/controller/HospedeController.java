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

import com.projetoHospetagem.entity.Hospede;
import com.projetoHospetagem.service.HospedeService;

@RestController
@RequestMapping("/hospede")
public class HospedeController {

	@Autowired
	private HospedeService hospedeService;

	public HospedeController(HospedeService hospedeService) {
		this.hospedeService = hospedeService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Hospede> buscarHospedeId(@PathVariable Long id) {
		Hospede hospede = hospedeService.buscarHospedesPorId(id);
		if (hospede != null) {
			return ResponseEntity.ok(hospede);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Hospede>> buscarTodosHospede() {
		List<Hospede> hospedes = hospedeService.buscarTodosHospedes();
		return ResponseEntity.ok(hospedes);
	}

	@PostMapping("/")
	public ResponseEntity<Hospede> salvaHospede(@RequestBody Hospede hospede) {
		Hospede saveHospede = hospedeService.salvarHospedes(hospede);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveHospede);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Hospede> alteraHospede(@PathVariable Long id, @RequestBody Hospede hospede) {
		Hospede atualizaHospede = hospedeService.atualizarHospede(id, hospede);
		if (atualizaHospede != null) {
			return ResponseEntity.ok(atualizaHospede);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagaHospede(@PathVariable Long id) {
		boolean apagado = hospedeService.apagarHospede(id);
		if (apagado) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
