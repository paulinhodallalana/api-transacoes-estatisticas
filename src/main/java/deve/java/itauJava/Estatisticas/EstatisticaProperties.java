package deve.java.itauJava.Estatisticas;


import org.springframework.boot.context.properties.ConfigurationProperties;



@ConfigurationProperties(prefix = "estatistica")
public record EstatisticaProperties(Integer segundos) {

}
