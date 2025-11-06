package br.com.fiap.bo;

import br.com.fiap.model.dao.AcompanhanteDAO;
import br.com.fiap.model.dao.MedicoDAO;
import br.com.fiap.model.to.AcompanhanteTO;
import br.com.fiap.model.to.MedicoTO;

import java.util.ArrayList;

public class MedicoBO {
    private MedicoDAO medicoDAO;

    public MedicoTO save (MedicoTO medico) {
        medicoDAO = new MedicoDAO();
        //regras de negocio futuras
        return medicoDAO.save(medico);
    }

    public ArrayList<MedicoTO> findAll() {
        medicoDAO = new MedicoDAO();
        // aqui se implementa a regra de negócios
        return medicoDAO.findAll();
    }

    public MedicoTO findByID(int idMedico) {
        medicoDAO = new MedicoDAO();
        // aqui se implementa a regra de negócios
        return medicoDAO.findByID(idMedico);
    }

    public boolean delete(int idMedico) {
        medicoDAO = new MedicoDAO();
        // aqui se implementa a regra de negocio
        return medicoDAO.delete(idMedico);
    }

    public MedicoTO update(MedicoTO medico) {
        medicoDAO = new MedicoDAO();
        // aqui se implementa a regra de negocio
        return medicoDAO.update(medico);
    }
}
