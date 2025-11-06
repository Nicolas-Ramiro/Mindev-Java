package br.com.fiap.bo;

import br.com.fiap.model.dao.TerapiaDAO;
import br.com.fiap.model.to.TerapiaTO;

import java.util.ArrayList;

public class TerapiaBO {
    private TerapiaDAO terapiaDAO;

    public TerapiaTO save (TerapiaTO terapia) {
        terapiaDAO = new TerapiaDAO();
        //regras de negocio futuras
        return terapiaDAO.save(terapia);
    }

    public ArrayList<TerapiaTO> findAll() {
        terapiaDAO = new TerapiaDAO();
        // aqui se implementa a regra de negócios
        return terapiaDAO.findAll();
    }

    public TerapiaTO findByID(int idTerapia) {
        terapiaDAO = new TerapiaDAO();
        // aqui se implementa a regra de negócios
        return terapiaDAO.findByID(idTerapia);
    }

    public boolean delete(int idTerapia) {
        terapiaDAO = new TerapiaDAO();
        // aqui se implementa a regra de negocio
        return terapiaDAO.delete(idTerapia);
    }

    public TerapiaTO update(TerapiaTO terapia) {
        terapiaDAO = new TerapiaDAO();
        // aqui se implementa a regra de negocio
        return terapiaDAO.update(terapia);
    }
}
