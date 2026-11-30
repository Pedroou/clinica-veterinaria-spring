package br.edu.ifrs.osorio.tads.clinicaveterinaria.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Animal;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Consulta;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.AnimalRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.ConsultaRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.service.RelatorioService;

@Controller
@RequestMapping("/relatorios")
public class RelatorioController {

    @Autowired
    private RelatorioService relatorioService;

    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private ConsultaRepository consultaRepository;

    @GetMapping
    public String relatorios() {
        return "relatorio/index";
    }

    @GetMapping("/animais")
    public ResponseEntity<byte[]> exibirRelatorioAnimais() {

        List<Animal> animais = animalRepository.findAllByOrderByNomeAsc();

        byte[] pdf = null;

        try {

            pdf = relatorioService.gerarRelatorioAnimais(animais);

        } catch (Exception e) {
            System.out.println("Erro ao gerar relatório: " + e.getMessage());

        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=RelatorioAnimais.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @GetMapping("/consultas")
    public ResponseEntity<byte[]> exibirRelatorioConsultas(
            @RequestParam("data_inicial") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate data_inicial,
            @RequestParam("data_final") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate data_final,
            @RequestParam(value = "situacao", required = false) String situacao) {

        List<Consulta> consultas;

        if (situacao != null && !situacao.isEmpty()) {
            consultas = consultaRepository.findByDataBetweenAndSituacaoOrderByDataAscHoraAsc(data_inicial, data_final, situacao);
        } else {
            consultas = consultaRepository.findByDataBetweenOrderByDataAscHoraAsc(data_inicial, data_final);
            situacao = "Todas";
        }

        byte[] pdf = null;

        try {

            pdf = relatorioService.gerarRelatorioPDFConsultasPorPeriodo(consultas, data_inicial, data_final, situacao);

        } catch (Exception e) {
            System.out.println("Erro ao gerar relatório: " + e.getMessage());

        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=RelatorioConsultas.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

}
