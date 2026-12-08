package br.com.infnet.missioncontrol.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;

@Getter
@Setter
@AllArgsConstructor
public class Astronauta {
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "País é obrigatório")
    private String pais;

    @NotNull(message = "Idade é obrigatória")
    @Min(value = 18, message = "A idade mínima é de 18 anos")
    private Integer idade;

    @Positive(message = "O valor deve ser positivo")
    @NotNull(message = "Anos de experiência é obrigatório")
    private Integer anosExperiencia;

    @NotNull(message = "Status é obrigatório")
    private StatusAstronauta status;
}

