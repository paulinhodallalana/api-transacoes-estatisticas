package deve.java.itauJava.Repository;

import deve.java.itauJava.Estatisticas.EstatisticaDTO;
import deve.java.itauJava.Transacao.TransacaoDTO.TransacaoDTO;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {

    //LISTA DAS TRANSAÇOES NUM ARRAYLIST
    private static final List<TransacaoDTO> listaTransacoes = new ArrayList<>();



    //SALVAR OS DADOS
    public void salvarDados(TransacaoDTO transacaoDTO){
        listaTransacoes.add(transacaoDTO);
        System.out.println("SALVOU!");
        System.out.println("Total: " + listaTransacoes.size());
        System.out.println("SALVOU HASH: " + this.hashCode());

    }

    //Limpar a cada 60 segundos



    //deletar os dados
    public  void deletarDados(){
        listaTransacoes.clear();
    }

    public EstatisticaDTO estatistica(OffsetDateTime horaInicial){

        System.out.println("Hora inicial: " + horaInicial);

        listaTransacoes.forEach(t -> {
            System.out.println("-----");
            System.out.println("Valor: " + t.getValor());
            System.out.println("Data transação: " + t.getDataHora());
            System.out.println("Agora: " + OffsetDateTime.now());
            System.out.println("Passou? " + (
                    t.getDataHora().isAfter(horaInicial) || t.getDataHora().isEqual(horaInicial)
            ));
        });

        final var summary = listaTransacoes.stream()
                .filter(t ->
                        t.getDataHora().isAfter(horaInicial) || t.getDataHora().isEqual(horaInicial)
                )
                .mapToDouble(t -> t.getValor().doubleValue())
                .summaryStatistics();

        return new EstatisticaDTO(
                summary.getCount(),
                summary.getAverage(),
                summary.getMax(),
                summary.getMin(),
                summary.getSum());
    }

}
