package br.com.fiap.bo;

import br.com.fiap.model.dao.EnderecoDAO;
import br.com.fiap.model.to.EnderecoTO;

import java.util.ArrayList;

public class EnderecoBO {
    private EnderecoDAO enderecoDAO;

    public EnderecoTO save (EnderecoTO endereco) {
        enderecoDAO = new EnderecoDAO();
        //regras de negocio futuras
        return enderecoDAO.save(endereco);
    }

    public ArrayList<EnderecoTO> findAll() {
        enderecoDAO = new EnderecoDAO();
        // aqui se implementa a regra de negócios
        return enderecoDAO.findAll();
    }

    public EnderecoTO findByID(int idEndereco) {
        enderecoDAO = new EnderecoDAO();
        // aqui se implementa a regra de negócios
        return enderecoDAO.findByID(idEndereco);
    }

    public boolean delete(int idEndereco) {
        enderecoDAO = new EnderecoDAO();
        // aqui se implementa a regra de negocio
        return enderecoDAO.delete(idEndereco);
    }

    public EnderecoTO update(EnderecoTO endereco) {
        enderecoDAO = new EnderecoDAO();
        // aqui se implementa a regra de negocio
        return enderecoDAO.update(endereco);
    }
}
