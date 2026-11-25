
package src.service;

import src.model.Equipamento;
import java.util.ArrayList;

public class EquipamentoService {

    private ArrayList<Equipamento> equipamentos = new ArrayList<>();
    private int proximoId = 1;

    public void cadastrarEquipamento(String patrimonio, String tipo,
                                     String marca, String modelo,
                                     String setor) {

        if (patrimonio.isBlank() || tipo.isBlank()
                || marca.isBlank() || modelo.isBlank()
                || setor.isBlank()) {
            System.out.println("Preencha todos os campos.");
            return;
        }

        for (Equipamento e : equipamentos) {
            if (e.getPatrimonio().equalsIgnoreCase(patrimonio)) {
                System.out.println("Patrimonio ja cadastrado.");
                return;
            }
        }

        Equipamento equipamento = new Equipamento(
            proximoId++, patrimonio, tipo, marca, modelo, setor
        );

        equipamentos.add(equipamento);

        System.out.println("Equipamento cadastrado com sucesso!");
    }

    public void listarEquipamentos() {

        if (equipamentos.isEmpty()) {
            System.out.println("Nenhum equipamento cadastrado.");
            return;
        }

        for (Equipamento e : equipamentos) {
            System.out.println("\n-------------------------");
            System.out.println("ID: " + e.getId());
            System.out.println("Patrimonio: " + e.getPatrimonio());
            System.out.println("Tipo: " + e.getTipo());
            System.out.println("Marca: " + e.getMarca());
            System.out.println("Modelo: " + e.getModelo());
            System.out.println("Setor: " + e.getSetor());
        }
    }
}
