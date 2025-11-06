package br.com.fiap.bo;

import br.com.fiap.model.dao.AcompanhanteDAO;
import br.com.fiap.model.dao.PacienteDAO;
import br.com.fiap.model.to.AcompanhanteTO;

import java.util.ArrayList;

public class AcompanhanteBO {
    private AcompanhanteDAO acompanhanteDAO;

    public AcompanhanteTO save (AcompanhanteTO acompanhante) {
        acompanhanteDAO = new AcompanhanteDAO();
        //regras de negocio futuras
        return acompanhanteDAO.save(acompanhante);
    }

    public ArrayList<AcompanhanteTO> findAll() {
        acompanhanteDAO = new AcompanhanteDAO();
        // aqui se implementa a regra de negócios
        return acompanhanteDAO.findAll();
    }

    public AcompanhanteTO findByID(int idAcompanhante) {
        acompanhanteDAO = new AcompanhanteDAO();
        // aqui se implementa a regra de negócios
        return acompanhanteDAO.findByID(idAcompanhante);
    }

    public boolean delete(int idAcompanhante) {
        acompanhanteDAO = new AcompanhanteDAO();
        // aqui se implementa a regra de negocio
        return acompanhanteDAO.delete(idAcompanhante);
    }

    public AcompanhanteTO update(AcompanhanteTO acompanhante) {
        acompanhanteDAO = new AcompanhanteDAO();
        // aqui se implementa a regra de negocio
        return acompanhanteDAO.update(acompanhante);
    }
}
