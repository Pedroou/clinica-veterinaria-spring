package br.edu.ifrs.osorio.tads.clinicaveterinaria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Veterinario;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {
    List<Veterinario> findByNomeContainingIgnoreCase(String nome);
}
