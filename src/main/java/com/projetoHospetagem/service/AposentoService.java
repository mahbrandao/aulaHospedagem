package com.projetoHospetagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoHospetagem.entity.Aposento;
import com.projetoHospetagem.repository.AposentoRepository;

@Service
public class AposentoService {

	final private AposentoRepository aposentoRepository;

	public AposentoService(AposentoRepository aposentoRepository) {
		this.aposentoRepository = aposentoRepository;
	}

	public List<Aposento> buscarTodosAposentos() {
		return aposentoRepository.findAll();
	}

	public Aposento buscarAposentosPorId(Long id) {
		Optional<Aposento> aposento = aposentoRepository.findById(id);
		return aposento.orElse(null);
	}

	public Aposento salvarAposentos(Aposento atAposento) {
		return aposentoRepository.save(atAposento);
	}

	public Aposento atualizarAposento(Long id, Aposento atAposento) {
		Optional<Aposento> exeAposento = aposentoRepository.findById(id);
		if (exeAposento.isPresent()) {
			atAposento.setId(id);
			return aposentoRepository.save(atAposento);
		} else {
			return null;
		}
	}

	public Boolean apagarAposento(Long id) {
		Optional<Aposento> exeAposento = aposentoRepository.findById(id);
		if (exeAposento.isPresent()) {
			aposentoRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
