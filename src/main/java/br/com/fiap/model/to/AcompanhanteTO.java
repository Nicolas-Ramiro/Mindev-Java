package br.com.fiap.model.to;

public class AcompanhanteTO {
    private int idAcompanhante;
    private int idPaciente;
    private String nomeAcompanhante;
    private String parentesco;

    public AcompanhanteTO(){}

    public AcompanhanteTO(int idAcompanhante, int idPaciente, String nomeAcompanhante, String parentesco) {
        this.idAcompanhante = idAcompanhante;
        this.idPaciente = idPaciente;
        this.nomeAcompanhante = nomeAcompanhante;
        this.parentesco = parentesco;
    }

    public int getIdAcompanhante() {
        return idAcompanhante;
    }

    public void setIdAcompanhante(int idAcompanhante) {
        this.idAcompanhante = idAcompanhante;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNomeAcompanhante() {
        return nomeAcompanhante;
    }

    public void setNomeAcompanhante(String nomeAcompanhante) {
        this.nomeAcompanhante = nomeAcompanhante;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }
}
