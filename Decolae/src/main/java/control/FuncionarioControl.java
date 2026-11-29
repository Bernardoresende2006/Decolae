/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import DAO.FuncionarioDAO;
import java.util.List;
import model.Funcionario;

public class FuncionarioControl {
    private FuncionarioDAO dao;
    
    public FuncionarioControl(){
        dao = new FuncionarioDAO();
    }
    
    public List<Funcionario> todosFuncionarios(){
        
        return dao.listarFuncionarios();
    }
    
    public boolean atualizar(Funcionario f) {
        
        return dao.atualizarFuncionario(f);
    }   
    
    public boolean removerFuncionario(String cpf){
        
        return dao.excluirFuncionario(cpf);
    }
    
    
}
