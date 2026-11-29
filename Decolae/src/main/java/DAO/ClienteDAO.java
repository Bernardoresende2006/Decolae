/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.Pessoa;
import tool.Conexao;

/**
 *
 * @author rot-civ
 */
public class ClienteDAO {
    
    private Connection c;
    
    public ClienteDAO(){
        this.c = Conexao.obterConexao();
    }
    
    public boolean salvar(String clienteCpf){
        
        String sql = "INSERT INTO empresa.cliente (cliente_cpf) VALUES (?) ON CONFLICT DO NOTHING";
        
        try(PreparedStatement stmt = c.prepareStatement(sql)){
            
            stmt.setString(1, clienteCpf);
            stmt.executeUpdate();
            return true;
            
         }catch(SQLException ex){

            return false;
        }
    }
    
    public boolean excluir(String clienteCpf){
        
        String sql = "DELETE FROM empresa.cliente WHERE cliente_cpf = ?";
        
        try(PreparedStatement stmt = c.prepareStatement(sql)){
             stmt.setString(1, clienteCpf);
             
             return stmt.executeUpdate() > 0;
             
        }catch(SQLException ex){

            return false;
        }
    }
}