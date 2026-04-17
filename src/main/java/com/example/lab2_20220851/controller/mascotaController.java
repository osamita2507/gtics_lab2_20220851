package com.example.lab2_20220851.controller;

import com.example.lab2_20220851.entity.Mascota;
import com.example.lab2_20220851.repository.MascotaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/mascota")
public class MascotaController {
    private final MascotaRepository mascotaRepository;


    public MascotaController(MascotaRepository mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }

    @GetMapping("/list")
    public String listar(@RequestParam(required = false) String texto, Model model) {
        model.addAttribute("empleados", employeeRepository.buscarEmpleados(texto));
        model.addAttribute("texto", texto);
        return "employee/list";
    }

}
