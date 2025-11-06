package br.com.fiap.model.to;

public class TerapiaTO {
    public int idTerapia;
    public String especialidade;
    public String frequencia;
    public String terapeutaResponsavel;

    public TerapiaTO(){}

    public TerapiaTO(int idTerapia, String especialidade, String frequencia, String terapeutaResponsavel) {
        this.idTerapia = idTerapia;
        this.especialidade = especialidade;
        this.frequencia = frequencia;
        this.terapeutaResponsavel = terapeutaResponsavel;
    }

    public int getIdTerapia() {
        return idTerapia;
    }

    public void setIdTerapia(int idTerapia) {
        this.idTerapia = idTerapia;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(String frequencia) {
        this.frequencia = frequencia;
    }

    public String getTerapeutaResponsavel() {
        return terapeutaResponsavel;
    }

    public void setTerapeutaResponsavel(String terapeutaResponsavel) {
        this.terapeutaResponsavel = terapeutaResponsavel;
    }
}
