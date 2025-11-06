package br.com.fiap.model.dao;

import br.com.fiap.model.to.TerapiaTO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TerapiaDAO {
    public TerapiaTO save(TerapiaTO terapia) {
        String sql = "insert into T_CH_TERAPIA (DS_ESPECIALIDADE, DS_FREQUENCIA, NM_TERAPEUTA_RESPONSAVEL) values(?, ?, ?)";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setString(1, terapia.getEspecialidade());
            ps.setString(2, terapia.getFrequencia());
            ps.setString(3, terapia.getTerapeutaResponsavel());
            if (ps.executeUpdate() > 0) {
                return terapia;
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
    public ArrayList<TerapiaTO> findAll() {
        ArrayList<TerapiaTO> terapias = new ArrayList<TerapiaTO>();
        String sql = "select * from T_CH_TERAPIA order by ID_TERAPIA";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();
            if (rs != null) {
                while (rs.next()) {
                    TerapiaTO terapia = new TerapiaTO();
                    terapia.setIdTerapia(rs.getInt("ID_TERAPIA"));
                    terapia.setEspecialidade(rs.getString("DS_ESPECIALIDADE"));
                    terapia.setFrequencia(rs.getString("DS_FREQUENCIA"));
                    terapia.setTerapeutaResponsavel(rs.getString("NM_TERAPEUTA_RESPONSAVEL"));
                    terapias.add(terapia);
                }
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return terapias;
    }

    public TerapiaTO findByID(int idTerapia) {
        TerapiaTO terapia = new TerapiaTO();
        String sql = "select * from T_CH_TERAPIA where ID_TERAPIA = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql))
        {
            ps.setInt(1, idTerapia);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                terapia.setIdTerapia(rs.getInt("ID_TERAPIA"));
                terapia.setEspecialidade(rs.getString("DS_ESPECIALIDADE"));
                terapia.setFrequencia(rs.getString("DS_FREQUENCIA"));
                terapia.setTerapeutaResponsavel(rs.getString("NM_TERAPEUTA_RESPONSAVEL"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return terapia;
    }

    public boolean delete(int idTerapia){
        String sql = "delete from T_CH_TERAPIA where ID_TERAPIA = ?";
        try(PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setInt(1,idTerapia);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public TerapiaTO update(TerapiaTO terapia) {
        String sql = "update T_CH_TERAPIA set DS_ESPECIALIDADE=? , DS_FREQUENCIA=?, NM_TERAPEUTA_RESPONSAVEL=? where ID_TERAPIA=?";
        try (PreparedStatement ps = ConnectionFactory.getConnection().prepareStatement(sql)){
            ps.setString(1, terapia.getEspecialidade());
            ps.setString(2, terapia.getFrequencia());
            ps.setString(3, terapia.getTerapeutaResponsavel());
            ps.setInt(4, terapia.getIdTerapia());
            if (ps.executeUpdate() > 0){
                return terapia;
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
