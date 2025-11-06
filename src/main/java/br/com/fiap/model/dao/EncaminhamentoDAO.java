package br.com.fiap.model.dao;

import br.com.fiap.model.to.EncaminhamentoTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EncaminhamentoDAO {
    public EncaminhamentoTO save(EncaminhamentoTO encaminhamento) {
        String sql = "insert into T_CH_ENCAMINHAMENTO (ID_PACIENTE, DS_DESTINO, DS_MOTIVO_ENCAMINHAMENTO) values(?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, encaminhamento.getIdPaciente());
            ps.setString(2, encaminhamento.getDestino());
            ps.setString(3, encaminhamento.getMotivoEncaminhamento());
            if (ps.executeUpdate() > 0) {
                return encaminhamento;
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }
    public ArrayList<EncaminhamentoTO> findAll() {
        ArrayList<EncaminhamentoTO> encaminhamentos = new ArrayList<EncaminhamentoTO>();
        String sql = "select * from T_CH_ENCAMINHAMENTO order by ID_ENCAMINHAMENTO";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    EncaminhamentoTO encaminhamento = new EncaminhamentoTO();
                    encaminhamento.setIdEncaminhamento(rs.getInt("ID_ENCAMINHAMENTO"));
                    encaminhamento.setIdPaciente(rs.getInt("ID_PACIENTE"));
                    encaminhamento.setDestino(rs.getString("DS_DESTINO"));
                    encaminhamento.setMotivoEncaminhamento(rs.getString("DS_MOTIVO_ENCAMINHAMENTO"));
                    encaminhamentos.add(encaminhamento);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return encaminhamentos;
    }

    public EncaminhamentoTO findByID(int idEncaminhamento) {
        EncaminhamentoTO encaminhamento = new EncaminhamentoTO();
        String sql = "select * from T_CH_ENCAMINHAMENTO where ID_ENCAMINHAMENTO = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, idEncaminhamento);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                encaminhamento.setIdEncaminhamento(rs.getInt("ID_ENCAMINHAMENTO"));
                encaminhamento.setIdPaciente(rs.getInt("ID_PACIENTE"));
                encaminhamento.setDestino(rs.getString("DS_DESTINO"));
                encaminhamento.setMotivoEncaminhamento(rs.getString("DS_MOTIVO_ENCAMINHAMENTO"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return encaminhamento;
    }

    public boolean delete(int idEncaminhamento){
        String sql = "delete from T_CH_ENCAMINHAMENTO where ID_ENCAMINHAMENTO = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idEncaminhamento);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }//ID_PACIENTE, DS_DESTINO, DS_MOTIVO_ENCAMINHAMENTO
    public EncaminhamentoTO update(EncaminhamentoTO encaminhamento) {
        String sql = "update T_CH_ENCAMINHAMENTO set ID_PACIENTE=? , DS_DESTINO=?, DS_MOTIVO_ENCAMINHAMENTO=? where ID_ENCAMINHAMENTO=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1, encaminhamento.getIdPaciente());
            ps.setString(2, encaminhamento.getDestino());
            ps.setString(3, encaminhamento.getMotivoEncaminhamento());
            ps.setInt(4, encaminhamento.getIdEncaminhamento());
            if (ps.executeUpdate() > 0){
                return encaminhamento;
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
