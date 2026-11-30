package br.edu.ifrs.osorio.tads.clinicaveterinaria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByNomeContainingIgnoreCase(String nome);

    List<Animal> findAllByOrderByNomeAsc();

    boolean existsByTutorId(Long tutorId);
}
