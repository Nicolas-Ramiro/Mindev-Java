package br.com.fiap.model.dao;

import br.com.fiap.model.to.EnderecoTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EnderecoDAO {
    public EnderecoTO save(EnderecoTO endereco) {
        String sql = "insert into T_CH_ENDERECO (ID_PACIENTE, DS_CEP, DS_RUA, DS_NUMERO, DS_BAIRRO, DS_ESTADO) values(?, ?, ?, ?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, endereco.getIdPaciente());
            ps.setString(2, endereco.getCEP());
            ps.setString(3, endereco.getRua());
            ps.setString(4, endereco.getNumero());
            ps.setString(5, endereco.getBairro());
            ps.setString(6, endereco.getEstado());
            if (ps.executeUpdate() > 0) {
                return endereco;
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

    public ArrayList<EnderecoTO> findAll() {
        ArrayList<EnderecoTO> enderecos = new ArrayList<EnderecoTO>();
        String sql = "select * from T_CH_ENDERECO order by ID_ENDERECO";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    EnderecoTO endereco = new EnderecoTO();
                    endereco.setIdEndereco(rs.getInt("ID_ENDERECO"));
                    endereco.setIdPaciente(rs.getInt("ID_PACIENTE"));
                    endereco.setCEP(rs.getString("DS_CEP"));
                    endereco.setRua(rs.getString("DS_RUA"));
                    endereco.setNumero(rs.getString("DS_NUMERO"));
                    endereco.setBairro(rs.getString("DS_BAIRRO"));
                    endereco.setEstado(rs.getString("DS_ESTADO"));
                    enderecos.add(endereco);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return enderecos;
    }

    public EnderecoTO findByID(int idEndereco) {
        EnderecoTO endereco = new EnderecoTO();
        String sql = "select * from T_CH_ENDERECO where ID_ENDERECO = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, idEndereco);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                endereco.setIdEndereco(rs.getInt("ID_ENDERECO"));
                endereco.setIdPaciente(rs.getInt("ID_PACIENTE"));
                endereco.setCEP(rs.getString("DS_CEP"));
                endereco.setRua(rs.getString("DS_RUA"));
                endereco.setNumero(rs.getString("DS_NUMERO"));
                endereco.setBairro(rs.getString("DS_BAIRRO"));
                endereco.setEstado(rs.getString("DS_ESTADO"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return endereco;
    }

    public boolean delete(int idEndereco){
        String sql = "delete from T_CH_ENDERECO where ID_ENDERECO = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idEndereco);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public EnderecoTO update(EnderecoTO endereco) {
        String sql = "update T_CH_ENDERECO set ID_PACIENTE=? , DS_CEP=?, DS_RUA=?, DS_NUMERO=?, DS_BAIRRO=?, DS_ESTADO=? where ID_ENDERECO=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1, endereco.getIdPaciente());
            ps.setString(2, endereco.getCEP());
            ps.setString(3, endereco.getRua());
            ps.setString(4, endereco.getNumero());
            ps.setString(5, endereco.getBairro());
            ps.setString(6, endereco.getEstado());
            ps.setInt(7, endereco.getIdEndereco());
            if (ps.executeUpdate() > 0){
                return endereco;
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
