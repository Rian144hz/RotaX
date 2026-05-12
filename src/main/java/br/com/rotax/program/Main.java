package br.com.rotax;
import main.java.br.com.rotax.model.Onibus;
import main.java.br.com.rotax.model.Veiculo;
import main.java.br.com.rotax.service.FrotaService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        FrotaService service = new FrotaService();

        // Testando o ? super: Aceita lista de Veiculo (pai) para guardar Onibus
        List<Veiculo> garagem = new ArrayList<>();
        service.cadastrarOnibus(garagem);

        // Testando o ? extends: Aceita lista de Onibus para ler como Veiculo
        List<Onibus> frotaLocal = new ArrayList<>();
        frotaLocal.add(new Onibus("BA-7890"));
        service.listarPlacas(frotaLocal);

        // Testando <T>: Retorno tipado sem necessidade de cast
        Onibus primeiro = service.obterPrimeiro(frotaLocal);
        System.out.println("Primeiro da lista: " + primeiro.getPlaca());
    }
}