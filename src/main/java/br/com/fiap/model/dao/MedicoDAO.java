package br.com.fiap.model.dao;

import br.com.fiap.model.to.MedicoTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MedicoDAO {

    public MedicoTO save(MedicoTO medico) {
        String sql = "INSERT INTO T_CH_MEDICO (DS_CRM, NM_MEDICO, DS_ESPECIALIDADE) VALUES (?, ?, ?)";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql, new String[] { "ID_MEDICO" })) {
            ps.setString(1, medico.getCrm());
            ps.setString(2, medico.getNomeMedico());
            ps.setString(3, medico.getEspecialidade());

            if (ps.executeUpdate() > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    medico.setIdMedico(rs.getInt(1));
                }
                return medico;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar médico: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }


    public ArrayList<MedicoTO> findAll() {
        ArrayList<MedicoTO> medicos = new ArrayList<MedicoTO>();
        String sql = "select * from T_CH_MEDICO order by ID_MEDICO";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    MedicoTO medico = new MedicoTO();
                    medico.setIdMedico(rs.getInt("ID_MEDICO"));
                    medico.setCrm(rs.getString("ds_crm"));
                    medico.setNomeMedico(rs.getString("nm_medico"));
                    medico.setEspecialidade(rs.getString("ds_especialidade"));
                    medicos.add(medico);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return medicos;
    }

    public MedicoTO findByID(int idMedico) {
        MedicoTO medico = new MedicoTO();
        String sql = "select * from T_CH_MEDICO where ID_MEDICO = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, idMedico);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                medico.setIdMedico(rs.getInt("ID_MEDICO"));
                medico.setCrm(rs.getString("ds_crm"));
                medico.setNomeMedico(rs.getString("nm_medico"));
                medico.setEspecialidade(rs.getString("ds_especialidade"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return medico;
    }

    public boolean delete(int idMedico){
        String sql = "delete from T_CH_MEDICO where ID_MEDICO = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idMedico);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public MedicoTO update(MedicoTO medico) {
        String sql = "update T_CH_MEDICO set ds_crm=? , nm_medico=?, ds_especialidade=? where ID_MEDICO=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setString(1, medico.getCrm());
            ps.setString(2, medico.getNomeMedico());
            ps.setString(3, medico.getEspecialidade());
            ps.setInt(4, medico.getIdMedico());
            if (ps.executeUpdate() > 0){
                return medico;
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
