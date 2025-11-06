package br.com.fiap.model.to;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MedicoTO {
    @NotNull
    public int idMedico;
    @NotNull
    public String crm;
    @NotBlank
    public String nomeMedico;
    @NotBlank
    public String especialidade;

    public MedicoTO(){}

    public MedicoTO(int idMedico, String crm, String nomeMedico, String especialidade) {
        this.idMedico = idMedico;
        this.crm = crm;
        this.nomeMedico = nomeMedico;
        this.especialidade = especialidade;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getNomeMedico() {
        return nomeMedico;
    }

    public void setNomeMedico(String nomeMedico) {
        this.nomeMedico = nomeMedico;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}
