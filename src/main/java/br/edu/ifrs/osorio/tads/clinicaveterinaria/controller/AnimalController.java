package br.edu.ifrs.osorio.tads.clinicaveterinaria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Animal;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.AnimalRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.ConsultaRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.TutorRepository;

@Controller
@RequestMapping("/animais")
public class AnimalController {

    @Autowired
    AnimalRepository repository;

    @Autowired
    TutorRepository tutorRepository;

    @Autowired
    ConsultaRepository consultaRepository;

    @GetMapping
    public String listar(@RequestParam(required = false) String nome, Model model) {
        if (nome != null && !nome.isEmpty()) {
            model.addAttribute("animais", repository.findByNomeContainingIgnoreCase(nome));
        } else {
            model.addAttribute("animais", repository.findAll());
        }
        model.addAttribute("nome", nome);
        return "animal/lista";
    }

    @GetMapping("/novo")
    public String novoAnimal(Model model) {
        model.addAttribute("animal", new Animal());
        model.addAttribute("tutores", tutorRepository.findAll());
        return "animal/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Animal animal) {
        repository.save(animal);
        return "redirect:/animais";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Animal animal = repository.findById(id).orElse(null);

        if (animal == null) {
            throw new IllegalArgumentException("Animal inválido: " + id);
        }

        model.addAttribute("animal", animal);
        model.addAttribute("tutores", tutorRepository.findAll());
        return "animal/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, Model model) {
        if (consultaRepository.existsByAnimalId(id)) {
            model.addAttribute("erro", "Não é possível excluir este animal, pois ele possui consultas cadastradas.");
            model.addAttribute("animais", repository.findAll());
            return "animal/lista";
        }

        repository.deleteById(id);
        return "redirect:/animais";
    }
}
