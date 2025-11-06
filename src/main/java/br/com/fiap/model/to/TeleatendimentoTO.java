package br.com.fiap.model.to;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class TeleatendimentoTO extends AtendimentoTO {

    private int idTeleatendimento;
    private String plataforma;
    private LocalTime horario;
    private String tipoChamada;
    private char acompanhanteNecessario; // 'S' ou 'N'

    public TeleatendimentoTO() {
        super();
    }

    public TeleatendimentoTO(int idAtendimento, int idPaciente, int idMedico, LocalDate data, String especialidade, int idTeleatendimento, String plataforma, LocalTime horario, String tipoChamada, char acompanhanteNecessario) {
        super(idAtendimento, idPaciente, idMedico, data, especialidade);
        this.idTeleatendimento = idTeleatendimento;
        this.plataforma = plataforma;
        this.horario = horario;
        this.tipoChamada = tipoChamada;
        this.acompanhanteNecessario = acompanhanteNecessario;
    }

    public int getIdTeleatendimento() {
        return idTeleatendimento;
    }

    public void setIdTeleatendimento(int idTeleatendimento) {
        this.idTeleatendimento = idTeleatendimento;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public String getTipoChamada() {
        return tipoChamada;
    }

    public void setTipoChamada(String tipoChamada) {
        this.tipoChamada = tipoChamada;
    }

    public char getAcompanhanteNecessario() {
        return acompanhanteNecessario;
    }

    public void setAcompanhanteNecessario(char acompanhanteNecessario) {
        this.acompanhanteNecessario = acompanhanteNecessario;
    }
}
