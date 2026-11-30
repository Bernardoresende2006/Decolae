/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
    
    public boolean existeTrajeto(String city_origem, String city_destino){
        
        String sql = "SELECT ";
        return true;
    }
}
