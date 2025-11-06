package br.com.fiap.bo;

import br.com.fiap.model.dao.EncaminhamentoDAO;
import br.com.fiap.model.to.EncaminhamentoTO;

import java.util.ArrayList;

public class EncaminhamentoBO {
    private EncaminhamentoDAO encaminhamentoDAO;

    public EncaminhamentoTO save (EncaminhamentoTO encaminhamento) {
        encaminhamentoDAO = new EncaminhamentoDAO();
        //regras de negocio futuras
        return encaminhamentoDAO.save(encaminhamento);
    }

    public ArrayList<EncaminhamentoTO> findAll() {
        encaminhamentoDAO = new EncaminhamentoDAO();
        // aqui se implementa a regra de negócios
        return encaminhamentoDAO.findAll();
    }

    public EncaminhamentoTO findByID(int idEncaminhamento) {
        encaminhamentoDAO = new EncaminhamentoDAO();
        // aqui se implementa a regra de negócios
        return encaminhamentoDAO.findByID(idEncaminhamento);
    }

    public boolean delete(int idEncaminhamento) {
        encaminhamentoDAO = new EncaminhamentoDAO();
        // aqui se implementa a regra de negocio
        return encaminhamentoDAO.delete(idEncaminhamento);
    }

    public EncaminhamentoTO update(EncaminhamentoTO encaminhamento) {
        encaminhamentoDAO = new EncaminhamentoDAO();
        // aqui se implementa a regra de negocio
        return encaminhamentoDAO.update(encaminhamento);
    }
}
