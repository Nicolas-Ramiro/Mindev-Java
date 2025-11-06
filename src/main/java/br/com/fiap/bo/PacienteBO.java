package br.com.fiap.bo;

import br.com.fiap.model.dao.PacienteDAO;
import br.com.fiap.model.to.PacienteTO;

import java.util.ArrayList;

public class PacienteBO {
    private PacienteDAO pacienteDAO;

    public PacienteTO save (PacienteTO paciente) {
        pacienteDAO = new PacienteDAO();
        //regras de negocio futuras
        return pacienteDAO.save(paciente);
    }

    public ArrayList<PacienteTO> findAll() {
        pacienteDAO = new PacienteDAO();
        // aqui se implementa a regra de negócios
        return pacienteDAO.findAll();
    }

    public PacienteTO findByID(int idPaciente) {
        pacienteDAO = new PacienteDAO();
        // aqui se implementa a regra de negócios
        return pacienteDAO.findByID(idPaciente);
    }

    public boolean delete(int idPaciente) {
        pacienteDAO = new PacienteDAO();
        // aqui se implementa a regra de negocio
        return pacienteDAO.delete(idPaciente);
    }

    public PacienteTO update(PacienteTO paciente) {
        pacienteDAO = new PacienteDAO();
        // aqui se implementa a regra de negocio
        return pacienteDAO.update(paciente);
    }
}
