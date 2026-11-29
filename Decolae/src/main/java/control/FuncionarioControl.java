/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import DAO.FuncionarioDAO;
import java.util.List;
import model.Funcionario;
import model.Pessoa;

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
    
    public boolean adicionarFuncionario_NovaPessoa(Pessoa p, Funcionario f){
        
        return dao.adicionarFuncionario_NovaPessoa(p,f);
    }
    
    public boolean adicionarFuncionario_JáCliente(String cpf, String Cargo, Float Salario, String gerente_cpf){
        
        return dao.adicionarFuncionario_JáCliente(cpf, Cargo, Salario, gerente_cpf);
    }
    
    public boolean existenciaFuncionario(String cpf){
        
        return dao.existe_emCliente(cpf);
    }
    
}
