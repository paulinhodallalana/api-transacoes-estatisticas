package deve.java.itauJava.Transacao.Service;


import deve.java.itauJava.Transacao.Controller.TransacoesController;
import deve.java.itauJava.Transacao.TransacaoDTO.TransacaoDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;


@Service
public class TransacaoService {

    public void validarTransacao(TransacaoDTO transacaoDTO){

        if (transacaoDTO == null) {
            throw new IllegalArgumentException("Transação não pode ser nula");
        }

        // valida null primeiro
        if (transacaoDTO.getValor() == null) {
            throw new IllegalArgumentException("Valor não pode ser nulo");
        }

        if (transacaoDTO.getDataHora() == null){
            throw new IllegalArgumentException("Data e hora devem ser preenchidos");
        }

        // depois regra de negócio
        if (transacaoDTO.getValor().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }

        if (transacaoDTO.getDataHora().isAfter(OffsetDateTime.now())){
            throw new IllegalArgumentException("Data não pode ser futura");
        }
    }
}



