package deve.java.itauJava.Transacao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.image.DataBuffer;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.OffsetDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transacao {

    private  BigDecimal valor;
    private Instant dataHora;
    private String endereco;


}
