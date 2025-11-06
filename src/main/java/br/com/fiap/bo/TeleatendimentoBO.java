package br.com.fiap.bo;

import br.com.fiap.model.dao.AtendimentoDAO;
import br.com.fiap.model.dao.TeleatendimentoDAO;
import br.com.fiap.model.to.AtendimentoTO;
import br.com.fiap.model.to.TeleatendimentoTO;

import java.util.ArrayList;

public class TeleatendimentoBO {
    private TeleatendimentoDAO teleDAO;
    private AtendimentoDAO atendimentoDAO;

    public TeleatendimentoTO save(TeleatendimentoTO tele) {
        atendimentoDAO = new AtendimentoDAO();
        teleDAO = new TeleatendimentoDAO();

        // 1️⃣ salva o atendimento base
        AtendimentoTO atendimento = new AtendimentoTO(
                tele.getIdAtendimento(),
                tele.getIdPaciente(),
                tele.getIdMedico(),
                tele.getData(),
                tele.getEspecialidade()
        );
        AtendimentoTO savedAtendimento = atendimentoDAO.save(atendimento);

        if (savedAtendimento == null) {
            return null;
        }

        // 2️⃣ vincula o id gerado no Teleatendimento
        tele.setIdAtendimento(savedAtendimento.getIdAtendimento());
        return teleDAO.save(tele);
    }

    public ArrayList<TeleatendimentoTO> findAll() {
        teleDAO = new TeleatendimentoDAO();
        return teleDAO.findAll();
    }

    public TeleatendimentoTO findByID(int id) {
        teleDAO = new TeleatendimentoDAO();
        return teleDAO.findByID(id);
    }

    public boolean delete(int id) {
        teleDAO = new TeleatendimentoDAO();
        return teleDAO.delete(id);
    }

    public TeleatendimentoTO update(TeleatendimentoTO teleatendimento) {
        teleDAO = new TeleatendimentoDAO();
        // aqui se implementa a regra de negocio
        return teleDAO.update(teleatendimento);
    }
}
