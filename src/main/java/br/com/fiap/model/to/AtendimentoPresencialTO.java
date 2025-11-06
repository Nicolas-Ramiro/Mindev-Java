package br.com.fiap.model.to;

import java.time.LocalDate;
import java.time.LocalTime;

public class AtendimentoPresencialTO extends AtendimentoTO{
    public int idAtendimentoPre;
    public String local;
    public String sala;
    public LocalTime horario;
    private char acompanhanteNecessario; // 'S' ou 'N'

    public AtendimentoPresencialTO(){}

    public AtendimentoPresencialTO(int idAtendimento, int idPaciente, int idMedico, LocalDate data, String especialidade, int idAtendimentoPre, String local, String sala, LocalTime horario, char acompanhanteNecessario) {
        super(idAtendimento, idPaciente, idMedico, data, especialidade);
        this.idAtendimentoPre = idAtendimentoPre;
        this.local = local;
        this.sala = sala;
        this.horario = horario;
        this.acompanhanteNecessario = acompanhanteNecessario;
    }

    public int getIdAtendimentoPre() {
        return idAtendimentoPre;
    }

    public void setIdAtendimentoPre(int idAtendimentoPre) {
        this.idAtendimentoPre = idAtendimentoPre;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public char getAcompanhanteNecessario() {
        return acompanhanteNecessario;
    }

    public void setAcompanhanteNecessario(char acompanhanteNecessario) {
        this.acompanhanteNecessario = acompanhanteNecessario;
    }
}
