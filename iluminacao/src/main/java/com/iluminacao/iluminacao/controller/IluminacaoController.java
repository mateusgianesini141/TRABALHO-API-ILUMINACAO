package com.iluminacao.iluminacao.controller;

import com.iluminacao.iluminacao.DTO.IluminacaoRequestDTO;
import com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO;


@RestController
@RequestMapping("/api/iluminacao")
@CrossOrigin(origins = "*")
public class IluminacaoController {

    private final service.IluminacaoService iluminacaoService;

    // Injeção de dependência
    public IluminacaoController(service.IluminacaoService iluminacaoService) {
        this.iluminacaoService = iluminacaoService;
    }

    @PostMapping
    public IluminacaoResponseDTO calcularIluminacao(@RequestBody IluminacaoRequestDTO request) {
        return iluminacaoService.calcularIluminacao(request);
    }
}