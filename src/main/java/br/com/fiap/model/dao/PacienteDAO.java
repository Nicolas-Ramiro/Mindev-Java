package br.com.fiap.model.dao;

import br.com.fiap.model.to.PacienteTO;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PacienteDAO {

    public PacienteTO save(PacienteTO paciente) {
        String sql = "INSERT INTO T_CH_PACIENTE (NM_PACIENTE, DS_CPF, NR_IDADE, DS_EMAIL, DS_TELEFONE) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql, new String[] { "ID_PACIENTE" })) {
            ps.setString(1, paciente.getNome());
            ps.setLong(2, paciente.getCpf());
            ps.setInt(3, paciente.getIdade());
            ps.setString(4, paciente.getEmail());
            ps.setLong(5, paciente.getTelefone());

            if (ps.executeUpdate() > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    paciente.setIdPaciente(rs.getInt(1));
                }
                return paciente;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar paciente: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }


    public ArrayList<PacienteTO> findAll() {
        ArrayList<PacienteTO> pacientes = new ArrayList<PacienteTO>();
        String sql = "select * from T_CH_PACIENTE order by ID_PACIENTE";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    PacienteTO paciente = new PacienteTO();
                    paciente.setIdPaciente(rs.getInt("ID_PACIENTE"));
                    paciente.setNome(rs.getString("NM_PACIENTE"));
                    paciente.setCpf(rs.getLong("DS_CPF"));
                    paciente.setIdade(rs.getInt("NR_IDADE"));
                    paciente.setEmail(rs.getString("DS_EMAIL"));
                    paciente.setTelefone(rs.getLong("DS_TELEFONE"));
                    pacientes.add(paciente);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return pacientes;
    }

    public PacienteTO findByID(int idPaciente) {
        PacienteTO paciente = new PacienteTO();
        String sql = "select * from T_CH_PACIENTE where ID_PACIENTE = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, idPaciente);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                paciente.setIdPaciente(rs.getInt("ID_PACIENTE"));
                paciente.setNome(rs.getString("nm_paciente"));
                paciente.setCpf(rs.getLong("DS_CPF"));
                paciente.setIdade(rs.getInt("NR_IDADE"));
                paciente.setEmail(rs.getString("DS_EMAIL"));
                paciente.setTelefone(rs.getLong("DS_TELEFONE"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return paciente;
    }

    public boolean delete(int idPaciente){
        String sql = "delete from T_CH_PACIENTE where ID_PACIENTE = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idPaciente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public PacienteTO update(PacienteTO paciente) {
        String sql = "update T_CH_PACIENTE set NM_PACIENTE=? , DS_CPF=?, NR_IDADE=?, DS_EMAIL=?, DS_TELEFONE=? where ID_PACIENTE=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setString(1, paciente.getNome());
            ps.setLong(2, paciente.getCpf());
            ps.setInt(3, paciente.getIdade());
            ps.setString(4, paciente.getEmail());
            ps.setLong(5, paciente.getTelefone());
            ps.setInt(6, paciente.getIdPaciente());
            if (ps.executeUpdate() > 0){
                return paciente;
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
