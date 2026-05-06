package service;

import org.springframework.stereotype.Service;

import com.iluminacao.iluminacao.DTO.IluminacaoRequestDTO;
import com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO;

@Service
public class IluminacaoService {

    private String modo = "MANUAL";
    private Double threshold = 50.0;
    private Double luminosidade = 0.0;
    private Boolean ledLigado = false;

    public com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO obterEstado() {
        return new com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO(modo, threshold, luminosidade, ledLigado);
    }

    public com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO configurar(com.iluminacao.iluminacao.DTO.IluminacaoRequestDTO dto) {

        if (dto.getModo() != null) {
            this.modo = dto.getModo();
        }

        if (dto.getThreshold() != null) {
            this.threshold = (Double) dto.getThreshold();
        }

        return obterEstado();
    }

    public com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO processarLuminosidade(Double valor) {

        this.luminosidade = valor;

        if ("AUTOMATICO".equalsIgnoreCase(modo)) {
            this.ledLigado = valor < threshold;
        }

        return obterEstado();
    }

    public com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO ligar() {

        if ("MANUAL".equalsIgnoreCase(modo)) {
            this.ledLigado = true;
        }

        return obterEstado();
    }

    public com.iluminacao.iluminacao.DTO.IluminacaoResponseDTO desligar() {

        if ("MANUAL".equalsIgnoreCase(modo)) {
            this.ledLigado = false;
        }

        return obterEstado();
    }

    public IluminacaoResponseDTO calcularIluminacao(IluminacaoRequestDTO request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calcularIluminacao'");
    }

    

}