package br.com.fiap.model.to;

import java.time.LocalDate;

public class AtendimentoTO {
    public int idAtendimento;
    public int idPaciente;
    public int idMedico;
    public LocalDate data;
    public String especialidade;

    public AtendimentoTO(){}

    public AtendimentoTO(int idAtendimento, int idPaciente, int idMedico, LocalDate data, String especialidade) {
        this.idAtendimento = idAtendimento;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.data = data;
        this.especialidade = especialidade;
    }

    public int getIdAtendimento() {
        return idAtendimento;
    }

    public void setIdAtendimento(int idAtendimento) {
        this.idAtendimento = idAtendimento;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}
