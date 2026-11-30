package br.edu.ifrs.osorio.tads.clinicaveterinaria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.AnimalRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.ConsultaRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.TutorRepository;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.repository.VeterinarioRepository;

@Controller
public class HomeController {

    @Autowired
    TutorRepository tutorRepository;

    @Autowired
    AnimalRepository animalRepository;

    @Autowired
    VeterinarioRepository veterinarioRepository;

    @Autowired
    ConsultaRepository consultaRepository;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("totalTutores", tutorRepository.count());
        model.addAttribute("totalAnimais", animalRepository.count());
        model.addAttribute("totalVeterinarios", veterinarioRepository.count());
        model.addAttribute("totalConsultas", consultaRepository.count());
        return "index";
    }
}
