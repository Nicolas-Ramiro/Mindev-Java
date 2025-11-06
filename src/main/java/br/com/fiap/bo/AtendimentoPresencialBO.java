package br.com.fiap.bo;

import br.com.fiap.model.dao.AtendimentoDAO;
import br.com.fiap.model.dao.AtendimentoPresencialDAO;
import br.com.fiap.model.to.AtendimentoPresencialTO;
import br.com.fiap.model.to.AtendimentoTO;


import java.util.ArrayList;

public class AtendimentoPresencialBO {
    private AtendimentoPresencialDAO presencialDAO;
    private AtendimentoDAO atendimentoDAO;

    public AtendimentoPresencialTO save(AtendimentoPresencialTO presencial) {
        atendimentoDAO = new AtendimentoDAO();
        presencialDAO = new AtendimentoPresencialDAO();

        // 1️⃣ salva o atendimento base
        AtendimentoTO atendimento = new AtendimentoTO(
                presencial.getIdAtendimento(),
                presencial.getIdPaciente(),
                presencial.getIdMedico(),
                presencial.getData(),
                presencial.getEspecialidade()
        );
        AtendimentoTO savedAtendimento = atendimentoDAO.save(atendimento);

        if (savedAtendimento == null) {
            return null;
        }

        // 2️⃣ vincula o id gerado no Atendimento Presencial
        presencial.setIdAtendimento(savedAtendimento.getIdAtendimento());
        return presencialDAO.save(presencial);
    }

    public ArrayList<AtendimentoPresencialTO> findAll() {
        presencialDAO = new AtendimentoPresencialDAO();
        return presencialDAO.findAll();
    }

    public AtendimentoPresencialTO findByID(int id) {
        presencialDAO = new AtendimentoPresencialDAO();
        return presencialDAO.findByID(id);
    }

    public boolean delete(int id) {
        presencialDAO = new AtendimentoPresencialDAO();
        return presencialDAO.delete(id);
    }

    public AtendimentoPresencialTO update(AtendimentoPresencialTO presencial) {
        presencialDAO = new AtendimentoPresencialDAO();
        // aqui se implementa a regra de negocio
        return presencialDAO.update(presencial);
    }

}
