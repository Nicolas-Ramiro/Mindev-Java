package br.com.fiap.model.dao;

import br.com.fiap.model.to.AtendimentoPresencialTO;

import java.sql.*;
import java.util.ArrayList;

public class AtendimentoPresencialDAO {
    public AtendimentoPresencialTO save(AtendimentoPresencialTO presencial) {
        String sql = "INSERT INTO T_CH_ATENDIMENTO_PRESENCIAL (ID_ATENDIMENTO, DS_LOCAL_ATENDIMENTO, DS_SALA, DT_HORARIO, FL_ACOMPANHANTE_NECESSARIO) VALUES (?, ?, ?, ?, ?)";


        try (PreparedStatement ps = ConnectionFactory.getConnection()
                .prepareStatement(sql, new String[]{"id_atendimento_presencial"})) {
            ps.setInt(1, presencial.getIdAtendimento()); // <-- esse aqui é o FK correto
            ps.setString(2, presencial.getLocal());
            ps.setString(3, presencial.getSala());
            ps.setTime(4, Time.valueOf(presencial.getHorario()));
            ps.setString(5, String.valueOf(presencial.getAcompanhanteNecessario()));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                // Recupera o id gerado automaticamente
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    presencial.setIdAtendimentoPre(rs.getInt(1));
                }
                return presencial;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar Atendimento Presencial: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public ArrayList<AtendimentoPresencialTO> findAll() {
        ArrayList<AtendimentoPresencialTO> lista = new ArrayList<>();

        String sql = """
            SELECT p.*, a.id_paciente, a.id_medico, a.dt_atendimento, a.ds_especialidade_consulta
            FROM t_ch_atendimento_presencial p
            INNER JOIN t_ch_atendimento a ON p.id_atendimento = a.id_atendimento
            ORDER BY p.id_atendimento_presencial
            """;

        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                AtendimentoPresencialTO presencial = new AtendimentoPresencialTO();
                presencial.setIdAtendimentoPre(rs.getInt("id_atendimento_presencial"));
                presencial.setIdAtendimento(rs.getInt("id_atendimento"));
                presencial.setIdPaciente(rs.getInt("id_paciente"));
                presencial.setIdMedico(rs.getInt("id_medico"));
                presencial.setData(rs.getDate("dt_atendimento").toLocalDate());
                presencial.setEspecialidade(rs.getString("ds_especialidade_consulta"));
                presencial.setLocal(rs.getString("ds_local_atendimento"));
                presencial.setSala(rs.getString("ds_sala"));
                presencial.setHorario(rs.getTime("dt_horario").toLocalTime());
                presencial.setAcompanhanteNecessario(rs.getString("fl_acompanhante_necessario").charAt(0));
                lista.add(presencial);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar Atendimentos Presenciais: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }

        return lista;
    }

    public AtendimentoPresencialTO findByID(int idPresencial) {
        AtendimentoPresencialTO presencial = null;

        String sql = """
            SELECT p.*, a.id_paciente, a.id_medico, a.dt_atendimento, a.ds_especialidade_consulta
            FROM t_ch_atendimento_presencial p
            INNER JOIN t_ch_atendimento a ON p.id_atendimento = a.id_atendimento
            WHERE p.id_atendimento_presencial = ?
            """;

        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idPresencial);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                presencial = new AtendimentoPresencialTO();
                presencial.setIdAtendimentoPre(rs.getInt("id_atendimento_presencial"));
                presencial.setIdAtendimento(rs.getInt("id_atendimento"));
                presencial.setIdPaciente(rs.getInt("id_paciente"));
                presencial.setIdMedico(rs.getInt("id_medico"));
                presencial.setData(rs.getDate("dt_atendimento").toLocalDate());
                presencial.setEspecialidade(rs.getString("ds_especialidade_consulta"));
                presencial.setLocal(rs.getString("ds_local_atendimento"));
                presencial.setSala(rs.getString("ds_sala"));
                presencial.setHorario(rs.getTime("dt_horario").toLocalTime());
                presencial.setAcompanhanteNecessario(rs.getString("fl_acompanhante_necessario").charAt(0));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar Atendimento Presencial: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }

        return presencial;
    }

    public boolean delete(int idPresencial) {
        String sql = "DELETE FROM t_ch_atendimento_presencial WHERE id_atendimento_presencial = ?";

        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idPresencial);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir Atendimento Presencial: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }

        return false;
    }


    public AtendimentoPresencialTO update(AtendimentoPresencialTO presencial) {
        String sql = "UPDATE t_ch_atendimento_presencial SET ds_local_atendimento = ?, ds_sala = ?, dt_horario = ?, fl_acompanhante_necessario = ? WHERE id_atendimento_presencial = ?";

        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setString(1, presencial.getLocal());
            ps.setString(2, presencial.getSala());
            ps.setTime(3, Time.valueOf(presencial.getHorario()));
            ps.setString(4, String.valueOf(presencial.getAcompanhanteNecessario()));
            ps.setInt(5, presencial.getIdAtendimentoPre());

            if (ps.executeUpdate() > 0) {
                return presencial;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar Atendimento Presencial: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }

        return null;
    }
}
