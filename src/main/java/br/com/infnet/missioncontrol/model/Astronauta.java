package br.com.infnet.missioncontrol.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Astronauta {
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "País é obrigatório")
    private String pais;

    @NotBlank(message = "Idade é obrigatória")
    private Integer idade;

    @NotBlank(message = "Anos de experiência é obrigatório")
    private Integer anosExperiencia;

    @NotBlank(message = "Status é obrigatório")
    private StatusAstronauta status;
}

