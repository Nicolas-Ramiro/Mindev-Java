package br.com.fiap.model.to;

public class ContatoTO {
    private int idContato;
    private String nomePacinente;
    private String email;
    private String mensagem;

    public ContatoTO(){}

    public ContatoTO(int idContato, String nomePacinente, String email, String mensagem) {
        this.idContato = idContato;
        this.nomePacinente = nomePacinente;
        this.email = email;
        this.mensagem = mensagem;
    }

    public int getIdContato() {
        return idContato;
    }

    public void setIdContato(int idContato) {
        this.idContato = idContato;
    }

    public String getNomePacinente() {
        return nomePacinente;
    }

    public void setNomePacinente(String nomePacinente) {
        this.nomePacinente = nomePacinente;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
