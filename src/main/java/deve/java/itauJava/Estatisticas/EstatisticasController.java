package deve.java.itauJava.Estatisticas;

import deve.java.itauJava.Repository.TransacaoRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/estatistica")
public class EstatisticasController {

    private final EstatisticaProperties estatisticaProperties;
    private final TransacaoRepository transacaoRepository;


    @GetMapping
    public ResponseEntity estatistica(){

        //log de requisição criado com lombok Slf4j
        log.info("calculando as estatisticas de trasaçoes: ");




    //calcular quantas transaçoes acontecem em N segundos
     final var horaInicial = OffsetDateTime
             .now()
             .minusSeconds(estatisticaProperties.segundos());


        return ResponseEntity.ok(transacaoRepository.estatistica(horaInicial));
    }



}
