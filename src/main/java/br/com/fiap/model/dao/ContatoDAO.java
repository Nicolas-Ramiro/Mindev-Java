package br.com.fiap.model.dao;

import br.com.fiap.model.to.ContatoTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ContatoDAO {
    public ContatoTO save(ContatoTO contato) {
        String sql = "insert into t_ch_contato (nm_paciente, ds_email, ds_mensagem) values(?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setString(1, contato.getNomePacinente());
            ps.setString(2, contato.getEmail());
            ps.setString(3, contato.getMensagem());
            if (ps.executeUpdate() > 0) {
                return contato;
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
    public ArrayList<ContatoTO> findAll() {
        ArrayList<ContatoTO> contatos = new ArrayList<ContatoTO>();
        String sql = "select * from t_ch_contato order by id_contato";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    ContatoTO contato = new ContatoTO();
                    contato.setIdContato(rs.getInt("id_acompanhante"));
                    contato.setNomePacinente(rs.getString("nm_paciente"));
                    contato.setEmail(rs.getString("ds_email"));
                    contato.setMensagem(rs.getString("ds_mensagem"));
                    contatos.add(contato);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return contatos;
    }

    public ContatoTO findByID(int idContato) {
        ContatoTO contato = new ContatoTO();
        String sql = "select * from t_ch_contato where id_contato = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, idContato);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                contato.setIdContato(rs.getInt("id_contato"));
                contato.setNomePacinente(rs.getString("nm_contato"));
                contato.setEmail(rs.getString("ds_email"));
                contato.setMensagem(rs.getString("ds_mensagem"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return contato;
    }

    public boolean delete(int idContato){
        String sql = "delete from t_ch_contato where id_contato = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idContato);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public ContatoTO update(ContatoTO contato) {
        String sql = "update t_ch_contato set nm_paciente=? , ds_email=?, ds_mensagem=? where id_contato=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setString(1, contato.getNomePacinente());
            ps.setString(2, contato.getEmail());
            ps.setString(3, contato.getMensagem());
            ps.setInt(4, contato.getIdContato());
            if (ps.executeUpdate() > 0){
                return contato;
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
