package br.edu.ifrs.osorio.tads.clinicaveterinaria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Veterinario;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.ConsultaRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.VeterinarioRepository;

@Controller
@RequestMapping("/veterinarios")
public class VeterinarioController {

    @Autowired
    VeterinarioRepository repository;

    @Autowired
    ConsultaRepository consultaRepository;

    @GetMapping
    public String listar(@RequestParam(required = false) String nome, Model model) {
        if (nome != null && !nome.isEmpty()) {
            model.addAttribute("veterinarios", repository.findByNomeContainingIgnoreCase(nome));
        } else {
            model.addAttribute("veterinarios", repository.findAll());
        }
        model.addAttribute("nome", nome);
        return "veterinario/lista";
    }

    @GetMapping("/novo")
    public String novoVeterinario(Model model) {
        model.addAttribute("veterinario", new Veterinario());
        return "veterinario/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Veterinario veterinario) {
        repository.save(veterinario);
        return "redirect:/veterinarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Veterinario veterinario = repository.findById(id).orElse(null);

        if (veterinario == null) {
            throw new IllegalArgumentException("Veterinário inválido: " + id);
        }

        model.addAttribute("veterinario", veterinario);
        return "veterinario/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, Model model) {
        if (consultaRepository.existsByVeterinarioId(id)) {
            model.addAttribute("erro", "Não é possível excluir este veterinário, pois ele possui consultas cadastradas.");
            model.addAttribute("veterinarios", repository.findAll());
            return "veterinario/lista";
        }

        repository.deleteById(id);
        return "redirect:/veterinarios";
    }
}
