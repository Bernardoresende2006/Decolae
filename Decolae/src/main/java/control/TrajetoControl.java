/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import DAO.TrajetoDAO;
import java.util.List;
import model.Trajeto;

public class TrajetoControl {
    
    private TrajetoDAO dao;
    
    public TrajetoControl(){
        
        dao = new TrajetoDAO();
    }
    
    public List<Trajeto> todosTrajetos(){
        
        return dao.listarTrajetos();
    }
    
    public boolean atualizar(Trajeto a, Trajeto n){
        
        return dao.atualizarTrajeto(a, n);
    }
    
    public boolean cadastrarTrajeto(Trajeto t){
        
        return dao.novoTrajeto(t);
    }
    
    public boolean removerTrajeto(Trajeto t){
        
        return dao.removerTrajeto(t);
    }
    
}
