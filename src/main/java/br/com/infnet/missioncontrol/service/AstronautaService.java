package br.com.infnet.missioncontrol.service;

import br.com.infnet.missioncontrol.model.Astronauta;
import br.com.infnet.missioncontrol.model.StatusAstronauta;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AstronautaService {
    private final ArrayList<Astronauta> astronautas = new ArrayList<>();
    private Long proximoId = 4L;

    public AstronautaService(TesteService testeService) {
        astronautas.add(
                new Astronauta(
                        1L,
                        "Ana Silva",
                        "Brasil",
                        34,
                        8,
                        StatusAstronauta.DISPONIVEL
                )
        );

        astronautas.add(
                new Astronauta(
                        2L,
                        "John Carter",
                        "Estados Unidos",
                        41,
                        15,
                        StatusAstronauta.EM_MISSAO
                )
        );

        astronautas.add(
                new Astronauta(
                        3L,
                        "Mei Lin",
                        "China",
                        29,
                        5,
                        StatusAstronauta.AFASTADO
                )
        );
    }

    public List<Astronauta> listarTodos() {
        return astronautas;
    }

    public List<Astronauta> filtrarPorStatus(StatusAstronauta status) {
        List<Astronauta> resultado = new ArrayList<>();
        for (Astronauta astronauta : astronautas) {
            if (astronauta.getStatus().equals(status)) {
                resultado.add(astronauta);
            }
        }
        return resultado;
    }

    public Optional<Astronauta> buscarPeloId(Long id) {
        for (Astronauta astronauta : astronautas) {
            if (astronauta.getId().equals(id)) {
                return Optional.of(astronauta);
            }
        }
        return Optional.empty();
    }

    public boolean remover(Long id) {
        return astronautas.removeIf(a -> a.getId().equals(id));
    }

    public boolean adicionar(Astronauta astronauta) {
        boolean jaExiste = astronautas.stream().anyMatch(a -> a.getNome().equals(astronauta.getNome()));
        if (jaExiste) {
            return false;
        }
        astronauta.setId(proximoId++);
        astronautas.add(astronauta);
        return true;
    }
}
