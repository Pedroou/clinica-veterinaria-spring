package br.edu.ifrs.osorio.tads.clinicaveterinaria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Consulta;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.AnimalRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.ConsultaRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.VeterinarioRepository;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    @Autowired
    ConsultaRepository repository;

    @Autowired
    AnimalRepository animalRepository;

    @Autowired
    VeterinarioRepository veterinarioRepository;

    @GetMapping
    public String listar(@RequestParam(required = false) String situacao, Model model) {
        if (situacao != null && !situacao.isEmpty()) {
            model.addAttribute("consultas", repository.findBySituacaoOrderByDataAscHoraAsc(situacao));
        } else {
            model.addAttribute("consultas", repository.findAllByOrderByDataAscHoraAsc());
        }
        model.addAttribute("situacao", situacao);
        return "consulta/lista";
    }

    @GetMapping("/novo")
    public String novaConsulta(Model model) {
        Consulta consulta = new Consulta();
        consulta.setSituacao("Agendada");

        model.addAttribute("consulta", consulta);
        model.addAttribute("animais", animalRepository.findAll());
        model.addAttribute("veterinarios", veterinarioRepository.findAll());
        return "consulta/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Consulta consulta) {
        repository.save(consulta);
        return "redirect:/consultas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Consulta consulta = repository.findById(id).orElse(null);

        if (consulta == null) {
            throw new IllegalArgumentException("Consulta inválida: " + id);
        }

        model.addAttribute("consulta", consulta);
        model.addAttribute("animais", animalRepository.findAll());
        model.addAttribute("veterinarios", veterinarioRepository.findAll());
        return "consulta/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/consultas";
    }
}
