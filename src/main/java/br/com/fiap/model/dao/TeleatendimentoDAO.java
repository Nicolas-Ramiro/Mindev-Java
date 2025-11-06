package br.com.fiap.model.dao;

import br.com.fiap.model.to.AtendimentoTO;
import br.com.fiap.model.to.TeleatendimentoTO;

import java.sql.*;
import java.util.ArrayList;

public class TeleatendimentoDAO {

    public TeleatendimentoTO save(TeleatendimentoTO tele) {
        String sql = "INSERT INTO t_ch_teleatendimento (id_atendimento, ds_plataforma, dt_horario, ds_tipo_chamada, fl_acompanhante_necessario) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = ConnectionFactory.getConnection()
                .prepareStatement(sql, new String[]{"id_teleatendimento"})) {
            ps.setInt(1, tele.getIdAtendimento());
            ps.setString(2, tele.getPlataforma());
            ps.setTime(3, Time.valueOf(tele.getHorario()));
            ps.setString(4, tele.getTipoChamada());
            ps.setString(5, String.valueOf(tele.getAcompanhanteNecessario()));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                // Recupera o id gerado automaticamente
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    tele.setIdTeleatendimento(rs.getInt(1));
                }
                return tele;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar Teleatendimento: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public ArrayList<TeleatendimentoTO> findAll() {
        ArrayList<TeleatendimentoTO> lista = new ArrayList<>();
        String sql = """
                SELECT t.*, a.id_paciente, a.id_medico, a.dt_atendimento, a.ds_especialidade_consulta
                FROM t_ch_teleatendimento t
                INNER JOIN t_ch_atendimento a ON t.id_atendimento = a.id_atendimento
                ORDER BY t.id_teleatendimento
                """;
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TeleatendimentoTO tele = new TeleatendimentoTO();
                tele.setIdTeleatendimento(rs.getInt("id_teleatendimento"));
                tele.setIdAtendimento(rs.getInt("id_atendimento"));
                tele.setIdPaciente(rs.getInt("id_paciente"));
                tele.setIdMedico(rs.getInt("id_medico"));
                tele.setData(rs.getDate("dt_atendimento").toLocalDate());
                tele.setEspecialidade(rs.getString("ds_especialidade_consulta"));
                tele.setPlataforma(rs.getString("ds_plataforma"));
                tele.setHorario(rs.getTime("dt_horario").toLocalTime());
                tele.setTipoChamada(rs.getString("ds_tipo_chamada"));
                tele.setAcompanhanteNecessario(rs.getString("fl_acompanhante_necessario").charAt(0));
                lista.add(tele);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao consultar Teleatendimentos: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return lista;
    }

    public TeleatendimentoTO findByID(int idTeleatendimento) {
        TeleatendimentoTO tele = null;
        String sql = """
                SELECT t.*, a.id_paciente, a.id_medico, a.dt_atendimento, a.ds_especialidade_consulta
                FROM t_ch_teleatendimento t
                INNER JOIN t_ch_atendimento a ON t.id_atendimento = a.id_atendimento
                WHERE t.id_teleatendimento = ?
                """;
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idTeleatendimento);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                tele = new TeleatendimentoTO();
                tele.setIdTeleatendimento(rs.getInt("id_teleatendimento"));
                tele.setIdAtendimento(rs.getInt("id_atendimento"));
                tele.setIdPaciente(rs.getInt("id_paciente"));
                tele.setIdMedico(rs.getInt("id_medico"));
                tele.setData(rs.getDate("dt_atendimento").toLocalDate());
                tele.setEspecialidade(rs.getString("ds_especialidade_consulta"));
                tele.setPlataforma(rs.getString("ds_plataforma"));
                tele.setHorario(rs.getTime("dt_horario").toLocalTime());
                tele.setTipoChamada(rs.getString("ds_tipo_chamada"));
                tele.setAcompanhanteNecessario(rs.getString("fl_acompanhante_necessario").charAt(0));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar Teleatendimento: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return tele;
    }

    public boolean delete(int idTeleatendimento) {
        String sql = "DELETE FROM t_ch_teleatendimento WHERE id_teleatendimento = ?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idTeleatendimento);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir Teleatendimento: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public TeleatendimentoTO update(TeleatendimentoTO teleatendimento) {
        String sql = "update t_ch_teleatendimento set ds_plataforma=?, ds_tipo_chamada=?, fl_acompanhante_necessario=? where id_teleatendimento=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setString(1, teleatendimento.getPlataforma());
            ps.setString(2, teleatendimento.getTipoChamada());
            ps.setString(3, String.valueOf(teleatendimento.getAcompanhanteNecessario()));
            ps.setInt(4, teleatendimento.getIdTeleatendimento());
            if (ps.executeUpdate() > 0){
                return teleatendimento;
            } else {
                return null;
            }
        }catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }
}
