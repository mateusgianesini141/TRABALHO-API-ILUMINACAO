package com.iluminacao.iluminacao.controller;

import com.iluminacao.iluminacao.DTO.IluminacaoRequestDTO;
import com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO;

import service.IluminacaoService;
    

@RestController
@RequestMapping("/iluminacao")
public class IluminacaoController { 

    private final IluminacaoService iluminacaoService;

    // Injeção de dependência
    public IluminacaoController(IluminacaoService iluminacaoService) {
        this.iluminacaoService = iluminacaoService;
    }

    @PostMapping
    public IluminacaoResponseDTO calcularIluminacao(@RequestBody IluminacaoRequestDTO request) {
        return iluminacaoService.calcularIluminacao(request);
    }
}

    