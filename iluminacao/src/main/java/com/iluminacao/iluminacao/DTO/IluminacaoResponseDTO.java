package com.iluminacao.iluminacao.DTO;

public class IluminacaoResponseDTO {
    private Double resultado;

    public IluminacaoResponseDTO(Double resultado) {
        this.resultado = resultado;
    }

    public IluminacaoResponseDTO(String modo, Double threshold, Double luminosidade, Boolean ledLigado) {
        //TODO Auto-generated constructor stub
    }

    public Double getResultado() {
        return resultado;
    }

    public void setResultado(Double resultado) {
        this.resultado = resultado;
    }
}