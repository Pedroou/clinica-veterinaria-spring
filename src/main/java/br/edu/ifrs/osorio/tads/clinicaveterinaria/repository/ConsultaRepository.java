package br.edu.ifrs.osorio.tads.clinicaveterinaria.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    List<Consulta> findAllByOrderByDataAscHoraAsc();

    List<Consulta> findBySituacaoOrderByDataAscHoraAsc(String situacao);

    List<Consulta> findByDataBetweenOrderByDataAscHoraAsc(LocalDate dataInicial, LocalDate dataFinal);

    List<Consulta> findByDataBetweenAndSituacaoOrderByDataAscHoraAsc(
            LocalDate dataInicial,
            LocalDate dataFinal,
            String situacao
    );

    boolean existsByAnimalId(Long animalId);

    boolean existsByVeterinarioId(Long veterinarioId);
}
