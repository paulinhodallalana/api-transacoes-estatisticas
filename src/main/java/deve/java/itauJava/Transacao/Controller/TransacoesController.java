package deve.java.itauJava.Transacao.Controller;

import deve.java.itauJava.Repository.TransacaoRepository;
import deve.java.itauJava.Transacao.Service.TransacaoService;
import deve.java.itauJava.Transacao.TransacaoDTO.TransacaoDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.Map;




@Slf4j
@RestController
@RequestMapping("/transacao")
public class TransacoesController {

    private final TransacaoService transacaoService;
    private final TransacaoRepository transacaoRepository;

    public TransacoesController(TransacaoService transacaoService, TransacaoRepository transacaoRepository) {
        this.transacaoService = transacaoService;
        this.transacaoRepository = transacaoRepository;
    }

    @PostMapping
    public ResponseEntity adiconar(@RequestBody TransacaoDTO transacaoDTO) {
        try {
            log.info("Recebendo nova transação: {}", transacaoDTO);
            log.info("Validação concluída com sucesso");
            transacaoService.validarTransacao(transacaoDTO);
            transacaoRepository.salvarDados(transacaoDTO);
            log.info("Transação salva com sucesso");
            return ResponseEntity.status(HttpStatus.CREATED).build();


        } catch (IllegalArgumentException exception) {

            log.warn("Erro de validação ao processar transação: {}", transacaoDTO);
            log.warn("Motivo: {}", exception.getMessage());

            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body(Map.of("erro", exception.getMessage()));
        } catch (Exception e) {

            log.error("Erro inesperado ao processar transação: {}", transacaoDTO, e);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("erro", e.getMessage()));

        }


    }

    @DeleteMapping
    public ResponseEntity deletar(){
        log.info("Solicitação para deletar todas as transações recebida");
        transacaoRepository.deletarDados();
        log.info("Todas as transações foram deletadas com sucesso");
        return ResponseEntity.status(HttpStatus.OK).build();
    }



}
