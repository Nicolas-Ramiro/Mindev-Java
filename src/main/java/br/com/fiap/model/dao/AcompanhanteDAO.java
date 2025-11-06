package br.com.fiap.model.dao;

import br.com.fiap.model.to.AcompanhanteTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AcompanhanteDAO {
    public AcompanhanteTO save(AcompanhanteTO acompanhante) {
        String sql = "insert into t_ch_acompanhante (nm_acompanhante, id_paciente, ds_parentesco) values(?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setString(1, acompanhante.getNomeAcompanhante());
            ps.setInt(2, acompanhante.getIdPaciente());
            ps.setString(3, acompanhante.getParentesco());
            if (ps.executeUpdate() > 0) {
                return acompanhante;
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
    public ArrayList<AcompanhanteTO> findAll() {
        ArrayList<AcompanhanteTO> acompanhantes = new ArrayList<AcompanhanteTO>();
        String sql = "select * from t_ch_acompanhante order by id_acompanhante";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    AcompanhanteTO acompanhante = new AcompanhanteTO();
                    acompanhante.setIdAcompanhante(rs.getInt("id_acompanhante"));
                    acompanhante.setNomeAcompanhante(rs.getString("nm_acompanhante"));
                    acompanhante.setIdPaciente(rs.getInt("id_paciente"));
                    acompanhante.setParentesco(rs.getString("ds_parentesco"));
                    acompanhantes.add(acompanhante);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return acompanhantes;
    }

    public AcompanhanteTO findByID(int idAcompanhante) {
        AcompanhanteTO acompanhante = new AcompanhanteTO();
        String sql = "select * from t_ch_acompanhante where id_acompanhante = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setLong(1, idAcompanhante);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                acompanhante.setIdAcompanhante(rs.getInt("id_acompanhante"));
                acompanhante.setNomeAcompanhante(rs.getString("nm_acompanhante"));
                acompanhante.setIdPaciente(rs.getInt("id_paciente"));
                acompanhante.setParentesco(rs.getString("ds_parentesco"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return acompanhante;
    }

    public boolean delete(int idAcompanhante){
        String sql = "delete from t_ch_acompanhante where id_acompanhante = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idAcompanhante);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public AcompanhanteTO update(AcompanhanteTO acompanhante) {
        String sql = "update t_ch_acompanhante set nm_acompanhante=? , id_paciente=?, ds_parentesco=? where id_acompanhante=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setString(1, acompanhante.getNomeAcompanhante());
            ps.setInt(2, acompanhante.getIdPaciente());
            ps.setString(3, acompanhante.getParentesco());
            ps.setInt(4, acompanhante.getIdAcompanhante());
            if (ps.executeUpdate() > 0){
                return acompanhante;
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
