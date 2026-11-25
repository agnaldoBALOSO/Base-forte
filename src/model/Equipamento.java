
package src.model;

public class Equipamento {

    private int id;
    private String patrimonio;
    private String tipo;
    private String marca;
    private String modelo;
    private String setor;

    public Equipamento(int id, String patrimonio, String tipo,
                       String marca, String modelo, String setor) {

        this.id = id;
        this.patrimonio = patrimonio;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.setor = setor;
    }

    public int getId() {
        return id;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getSetor() {
        return setor;
    }
}
