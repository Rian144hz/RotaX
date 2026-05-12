package main.java.br.com.rotax.service;
import main.java.br.com.rotax.model.Onibus;
import main.java.br.com.rotax.model.Veiculo;

import java.util.List;

public class FrotaService {

    // Exemplo de ? super (Consumer) -> Permite ADICIONAR
    public void cadastrarOnibus(List<? super Onibus> lista) {
        lista.add(new Onibus("PA-2026"));
    }

    // Exemplo de ? extends (Producer) -> Permite LER
    public void listarPlacas(List<? extends Veiculo> lista) {
        for (Veiculo v : lista) {
            System.out.println("Placa: " + v.getPlaca());
        }
    }

    // Exemplo de Generics Fixo <T> -> Mantém o tipo original
    public <T> T obterPrimeiro(List<T> lista) {
        return lista.isEmpty() ? null : lista.get(0);
    }
}
