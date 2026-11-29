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
import model.Funcionario;
import model.Pessoa;
import tool.Conexao;

public class FuncionarioDAO {
    
    private Connection c;
    
    public FuncionarioDAO(){
        this.c = Conexao.obterConexao();
    }
    
    public ArrayList<Funcionario> listarFuncionarios(){
        
        ArrayList<Funcionario> FuncResults = new ArrayList<>();
        
        String sql = "SELECT cpf, nome, email, sexo, data_nascimento, cargo, salario "
                + "FROM empresa.funcionario, empresa.pessoa "
                + "WHERE funcionario_cpf= cpf "
                + "AND cpf NOT IN "
                    + "(SELECT funcionario_cpf "
                    + "FROM empresa.funcionario "
                    + "WHERE cargo = 'Gerente')";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            ResultSet resultado = consulta.executeQuery();
            
            while(resultado.next()){
                Funcionario f = new Funcionario();
                f.setCpf(resultado.getString("cpf"));
                f.setNome(resultado.getString("nome"));
                f.setEmail(resultado.getString("email"));
                f.setSexo(resultado.getString("sexo"));
                f.setDataNascimento(resultado.getDate("data_nascimento"));
                f.setCargo(resultado.getString("cargo"));
                f.setSalario(resultado.getFloat("salario"));
                FuncResults.add(f);
                
            }
        } catch(SQLException ex){
            Logger.getLogger(FuncionarioDAO.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Erro: " + ex.getMessage());
        }
        return FuncResults;
    }
    
    public boolean atualizarFuncionario(Funcionario f){
        
        String sql_funcionario = "UPDATE empresa.funcionario SET cargo = ?, salario = ? WHERE funcionario_cpf = ?";
        String sql_pessoa = "UPDATE empresa.pessoa SET nome = ?, data_nascimento = ?, sexo = ?, email = ? WHERE cpf = ?";        
        try {
            c.setAutoCommit(false); 
            
            try (PreparedStatement stmtPessoa = c.prepareStatement(sql_pessoa)) {
                stmtPessoa.setString(1, f.getNome());
                
                java.sql.Date dataSql = (f.getDataNascimento() != null) 
                    ? new java.sql.Date(f.getDataNascimento().getTime()) 
                    : null;
                stmtPessoa.setDate(2, dataSql);
                
                stmtPessoa.setString(3, f.getSexo());
                stmtPessoa.setString(4, f.getEmail());
                stmtPessoa.setString(5, f.getCpf());
                stmtPessoa.executeUpdate();
            }
            
            try (PreparedStatement stmtFuncionario = c.prepareStatement(sql_funcionario)) {
                stmtFuncionario.setString(1, f.getCargo());
                stmtFuncionario.setFloat(2, f.getSalario());
                stmtFuncionario.setString(3, f.getCpf());
                stmtFuncionario.executeUpdate();
            }
            
            c.commit(); 
            c.setAutoCommit(true); 
            return true;
            
        } catch (SQLException ex) {
            return false;
        }
    }
    
    public boolean excluirFuncionario(String cpf){
   
        String sql1 = "DELETE FROM empresa.funcionario WHERE funcionario_cpf = ?";

        try(PreparedStatement stmt = c.prepareStatement(sql1)){
            stmt.setString(1, cpf);
            int linhasAfetadas = stmt.executeUpdate();

            if(linhasAfetadas == 0){
                return false;
            }
        } catch(SQLException ex){
            return false;
        }

        if(existe_emCliente(cpf)){
            return true; 
        }

        String sql2 = "DELETE FROM empresa.pessoa WHERE cpf = ?";

        try(PreparedStatement stmt = c.prepareStatement(sql2)){
            stmt.setString(1, cpf);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch(SQLException ex){
            return false;
        }
    }
    
    public boolean existe_emCliente(String cpf){
        //Aqui se o funcionário não tiver cadastrado como cliente, ele também vai ser apagado na table pessoa
        String sql = "SELECT cliente_cpf FROM empresa.cliente WHERE cliente_cpf = ?";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            consulta.setString(1, cpf);
            ResultSet resultado = consulta.executeQuery();
            return resultado.next();
            
        }catch(SQLException ex){

            return true;
        }
        
    }
    
    public boolean adicionarFuncionario_NovaPessoa(Pessoa p, Funcionario f){
              
        String sql = "SELECT cpf, nome, email, sexo, data_nascimento"
                    + "FROM empresa.pessoa"
                    + "WHERE cpf = ?j";
        return true;
        
    }
    
    public boolean adicionarFuncionario_JáCliente(String cpf, String Cargo, Float Salario, String g_cpf){
        
        String sql = "INSERT INTO empresa.funcionario (funcionario_cpf, salario, cargo, gerente_cpf) VALUES (?, ?, ?, ?)";
        
        try(PreparedStatement stmt = c.prepareStatement(sql)){
            stmt.setString(1, cpf);
            stmt.setString(2, Cargo);
            stmt.setFloat(3, Salario);
            stmt.setString(4, g_cpf);
            stmt.executeUpdate();
            
            return true;
            
        }catch(SQLException ex){

            return false;
        }
        
    }
    
}
