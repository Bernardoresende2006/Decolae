/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Trajeto;
import tool.Conexao;

public class TrajetoDAO {
    
    private Connection c;
    
    public TrajetoDAO(){
        this.c = Conexao.obterConexao();
    }
    
    public ArrayList<Trajeto> listarTrajetos(){
        
        ArrayList<Trajeto> TodosTrajetos = new ArrayList<>();
        
        String sql = "SELECT cidade_origem, cidade_destino, horario_partida, horario_chegada "
                + "FROM empresa.trajeto";  
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            ResultSet resultado = consulta.executeQuery();
            while(resultado.next()){
                Trajeto t = new Trajeto();
                t.setOrigem(resultado.getString("cidade_origem"));
                t.setDestino(resultado.getString("cidade_destino"));
                t.setHoraPartida(resultado.getObject("horario_partida", LocalTime.class));
                t.setHoraChegada(resultado.getObject("horario_chegada", LocalTime.class));
                TodosTrajetos.add(t);
            }
        } catch(SQLException ex){
            Logger.getLogger(FuncionarioDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return TodosTrajetos;
        
    }
    
    public boolean atualizarTrajeto(Trajeto antigo, Trajeto novo){
        String sql = "UPDATE empresa.trajeto SET cidade_origem = ?, cidade_destino = ?, horario_partida = ?, horario_chegada = ? "
                + "WHERE cidade_origem = ? AND cidade_destino = ? AND horario_partida = ? AND horario_chegada = ?";
        try {
            c.setAutoCommit(false); 
            
            try (PreparedStatement consulta = c.prepareStatement(sql)) {
                consulta.setString(1, novo.getOrigem());
                consulta.setString(2, novo.getDestino());
                consulta.setObject(3, novo.getHoraPartida());
                consulta.setObject(4, novo.getHoraChegada());
                consulta.setString(5, antigo.getOrigem());
                consulta.setString(6, antigo.getDestino());
                consulta.setObject(7, antigo.getHoraPartida());
                consulta.setObject(8, antigo.getHoraChegada());
                
                 int linhasAfetadas = consulta.executeUpdate();
            
                if (linhasAfetadas == 0) {
                    c.rollback();
                    return false;
                }
            }
            
            c.commit(); 
            c.setAutoCommit(true); 
            return true;
            
        } catch (SQLException ex) {
            return false;
        }
    }
    
    public boolean novoTrajeto(Trajeto t){
        
        String sql = "INSERT INTO empresa.trajeto (cidade_origem, cidade_destino, horario_partida, horario_chegada) "
                + "VALUES (?, ?, ?, ?)";
        if(existenciaTrajeto(t)){
            return false;
        }
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
                consulta.setString(1, t.getOrigem());
                consulta.setString(2, t.getDestino());
                consulta.setObject(3, t.getHoraPartida());
                consulta.setObject(4, t.getHoraChegada());
                consulta.executeUpdate();
                
        }catch(SQLException ex){

            return false;
        }
        return true;
    }
    
    public boolean removerTrajeto(Trajeto t){
        
        String sql = "DELETE FROM empresa.trajeto "
                + "WHERE cidade_origem = ? AND cidade_destino = ? AND horario_partida = ? AND horario_chegada = ?";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            consulta.setString(1, t.getOrigem());
            consulta.setString(2, t.getDestino());
            consulta.setObject(3, t.getHoraPartida());
            consulta.setObject(4, t.getHoraChegada());
            int linhasAfetadas = consulta.executeUpdate();

            if(linhasAfetadas == 0){
                return false;
            }
        } catch(SQLException ex){
            return false;
        }
        return true;
    }
    
    public boolean existenciaTrajeto(Trajeto t){
        
        String sql = "SELECT cidade_origem "
                + "FROM empresa.trajeto "
                + "WHERE cidade_origem = ? AND cidade_destino = ? AND horario_partida = ? AND horario_chegada = ?";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
                consulta.setString(1, t.getOrigem());
                consulta.setString(2, t.getDestino());
                consulta.setObject(3, t.getHoraPartida());
                consulta.setObject(4, t.getHoraChegada());
                ResultSet resultado = consulta.executeQuery();
                return resultado.next();
                
        }catch(SQLException ex){

            return true;
        }
    }
    
}
