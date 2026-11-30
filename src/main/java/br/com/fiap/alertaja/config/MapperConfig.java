package br.com.fiap.alertaja.config;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.*;

@Configuration
public class MapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        // Evita que o ModelMapper tente mapear implicitamente campos como
        // "usuarioId"/"categoriaId" para propriedades aninhadas (usuario.id),
        // o que quebra os endpoints de Ocorrencia e Comentario.
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true);
        return modelMapper;
    }
}
