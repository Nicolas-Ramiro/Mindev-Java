package br.com.fiap.model.dao;

import br.com.fiap.model.to.AcompanhanteTO;
import br.com.fiap.model.to.AtendimentoTO;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AtendimentoDAO {
    public AtendimentoTO save(AtendimentoTO atendimento) {
        String sql = "INSERT INTO t_ch_atendimento (id_paciente, ID_MEDICO, dt_atendimento, ds_especialidade_consulta) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = ConnectionFactory.getConnection()
                .prepareStatement(sql, new String[]{"id_atendimento"})) {

            ps.setInt(1, atendimento.getIdPaciente());
            ps.setInt(2, atendimento.getIdMedico());
            ps.setDate(3, Date.valueOf(atendimento.getData()));
            ps.setString(4, atendimento.getEspecialidade());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    atendimento.setIdAtendimento(rs.getInt(1));
                }
                return atendimento;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar Atendimento: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public ArrayList<AtendimentoTO> findAll() {
        ArrayList<AtendimentoTO> atendimentos = new ArrayList<AtendimentoTO>();
        String sql = "select * from t_ch_atendimento order by id_atendimento";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    AtendimentoTO atendimento = new AtendimentoTO();
                    atendimento.setIdAtendimento(rs.getInt("id_atendimento"));
                    atendimento.setIdPaciente(rs.getInt("id_paciente"));
                    atendimento.setIdMedico(rs.getInt("id_medico"));
                    atendimento.setData(rs.getDate("dt_atendimento").toLocalDate());
                    atendimento.setEspecialidade(rs.getString("ds_especialidade_consulta"));
                    atendimentos.add(atendimento);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return atendimentos;
    }

    public AtendimentoTO findByID(int idAtendimento) {
        AtendimentoTO atendimento = new AtendimentoTO();
        String sql = "select * from t_ch_atendimento where id_atendimento = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, idAtendimento);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                atendimento.setIdAtendimento(rs.getInt("id_atendimento"));
                atendimento.setIdPaciente(rs.getInt("id_paciente"));
                atendimento.setIdMedico(rs.getInt("id_medico"));
                atendimento.setData(rs.getDate("dt_atendimento").toLocalDate());
                atendimento.setEspecialidade(rs.getString("ds_especialidade_consulta"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return atendimento;
    }

    public boolean delete(int idAtendimento){
        String sql = "delete from t_ch_atendimento where id_atendimento = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idAtendimento);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }
    //id_paciente, id_medico, dt_atendimento, ds_especialidade_consulta
    public AtendimentoTO update(AtendimentoTO atendimento) {
        String sql = "update t_ch_atendimento set id_paciente=? , id_medico=?, dt_atendimento=?, ds_especialidade_consulta=? where id_atendimento=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1, atendimento.getIdPaciente());
            ps.setInt(2, atendimento.getIdMedico());
            ps.setDate(3, Date.valueOf(atendimento.getData()));
            ps.setString(4, atendimento.getEspecialidade());
            ps.setInt(5, atendimento.getIdAtendimento());
            if (ps.executeUpdate() > 0){
                return atendimento;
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
