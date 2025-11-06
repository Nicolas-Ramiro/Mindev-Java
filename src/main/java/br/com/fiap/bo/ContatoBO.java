package br.com.fiap.bo;

import br.com.fiap.model.dao.ContatoDAO;
import br.com.fiap.model.to.ContatoTO;

import java.util.ArrayList;

public class ContatoBO {
    private ContatoDAO contatoDAO;

    public ContatoTO save (ContatoTO contato) {
        contatoDAO = new ContatoDAO();
        //regras de negocio futuras
        return contatoDAO.save(contato);
    }

    public ArrayList<ContatoTO> findAll() {
        contatoDAO = new ContatoDAO();
        // aqui se implementa a regra de negócios
        return contatoDAO.findAll();
    }

    public ContatoTO findByID(int idContato) {
        contatoDAO = new ContatoDAO();
        // aqui se implementa a regra de negócios
        return contatoDAO.findByID(idContato);
    }

    public boolean delete(int idContato) {
        contatoDAO = new ContatoDAO();
        // aqui se implementa a regra de negocio
        return contatoDAO.delete(idContato);
    }

    public ContatoTO update(ContatoTO contato) {
        contatoDAO = new ContatoDAO();
        // aqui se implementa a regra de negocio
        return contatoDAO.update(contato);
    }
}
