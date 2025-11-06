package br.com.fiap.bo;

import br.com.fiap.model.dao.AcompanhanteDAO;
import br.com.fiap.model.dao.AtendimentoDAO;
import br.com.fiap.model.dao.MedicoDAO;
import br.com.fiap.model.dao.PacienteDAO;
import br.com.fiap.model.to.AcompanhanteTO;
import br.com.fiap.model.to.AtendimentoTO;

import java.util.ArrayList;

public class AtendimentoBO {
    private AtendimentoDAO atendimentoDAO;

    public AtendimentoTO save (AtendimentoTO atendimento) {
        atendimentoDAO = new AtendimentoDAO();
        if (new PacienteDAO().findByID(atendimento.getIdPaciente()) == null ||
                new MedicoDAO().findByID(atendimento.getIdMedico()) == null) {
            throw new IllegalArgumentException("Paciente ou médico inexistente.");
        }
        return atendimentoDAO.save(atendimento);
    }

    public ArrayList<AtendimentoTO> findAll() {
        atendimentoDAO = new AtendimentoDAO();
        // aqui se implementa a regra de negócios
        return atendimentoDAO.findAll();
    }

    public AtendimentoTO findByID(int idAtendimento) {
        atendimentoDAO = new AtendimentoDAO();
        // aqui se implementa a regra de negócios
        return atendimentoDAO.findByID(idAtendimento);
    }

    public boolean delete(int idAtendimento) {
        atendimentoDAO = new AtendimentoDAO();
        // aqui se implementa a regra de negocio
        return atendimentoDAO.delete(idAtendimento);
    }

    public AtendimentoTO update(AtendimentoTO atendimento) {
        atendimentoDAO = new AtendimentoDAO();
        // aqui se implementa a regra de negocio
        return atendimentoDAO.update(atendimento);
    }
}
