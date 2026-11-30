package br.edu.ifrs.osorio.tads.clinicaveterinaria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Tutor;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.AnimalRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.TutorRepository;

@Controller
@RequestMapping("/tutores")
public class TutorController {

    @Autowired
    TutorRepository repository;

    @Autowired
    AnimalRepository animalRepository;

    @GetMapping
    public String listar(@RequestParam(required = false) String nome, Model model) {
        if (nome != null && !nome.isEmpty()) {
            model.addAttribute("tutores", repository.findByNomeContainingIgnoreCase(nome));
        } else {
            model.addAttribute("tutores", repository.findAll());
        }
        model.addAttribute("nome", nome);
        return "tutor/lista";
    }

    @GetMapping("/novo")
    public String novoTutor(Model model) {
        model.addAttribute("tutor", new Tutor());
        return "tutor/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Tutor tutor) {
        repository.save(tutor);
        return "redirect:/tutores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Tutor tutor = repository.findById(id).orElse(null);

        if (tutor == null) {
            throw new IllegalArgumentException("Tutor inválido: " + id);
        }

        model.addAttribute("tutor", tutor);
        return "tutor/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, Model model) {
        if (animalRepository.existsByTutorId(id)) {
            model.addAttribute("erro", "Não é possível excluir este tutor, pois ele possui animais cadastrados.");
            model.addAttribute("tutores", repository.findAll());
            return "tutor/lista";
        }

        repository.deleteById(id);
        return "redirect:/tutores";
    }
}
