package br.com.fiap.model.to;

public class EncaminhamentoTO {
    private int idEncaminhamento;
    private int idPaciente;
    private String destino;
    private String motivoEncaminhamento;

    public EncaminhamentoTO(){}

    public EncaminhamentoTO(int idEncaminhamento, int idPaciente, String destino, String motivoEncaminhamento) {
        this.idEncaminhamento = idEncaminhamento;
        this.idPaciente = idPaciente;
        this.destino = destino;
        this.motivoEncaminhamento = motivoEncaminhamento;
    }

    public int getIdEncaminhamento() {
        return idEncaminhamento;
    }

    public void setIdEncaminhamento(int idEncaminhamento) {
        this.idEncaminhamento = idEncaminhamento;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getMotivoEncaminhamento() {
        return motivoEncaminhamento;
    }

    public void setMotivoEncaminhamento(String motivoEncaminhamento) {
        this.motivoEncaminhamento = motivoEncaminhamento;
    }
}
