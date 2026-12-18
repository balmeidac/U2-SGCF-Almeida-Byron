
package com.uteq.sgcf.controller;

import com.uteq.sgcf.service.BodegaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BodegaWebController {

    private final BodegaService bodegaService;

    public BodegaWebController(BodegaService bodegaService) {
        this.bodegaService = bodegaService;
    }

    @GetMapping("/bodegas")
    public String listarBodegas(Model model) {
        model.addAttribute("bodegas", bodegaService.listar());
        return "bodegas";
    }
}
