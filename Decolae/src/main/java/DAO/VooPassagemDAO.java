
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Passagem;
import tool.Conexao;

public class VooPassagemDAO {
    
    private Connection c;
    
    public VooPassagemDAO(){
        this.c = Conexao.obterConexao();
    }
    
    public ArrayList<String> consultaOrigemDestinoVoos(){
        ArrayList<String> cidadeResultados = new ArrayList<>();
        
        String sql = "SELECT cidade_origem, cidade_destino FROM empresa.voo";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            ResultSet resultado = consulta.executeQuery();
                          
            while(resultado.next()){
                cidadeResultados.add(resultado.getString("cidade_origem"));
                cidadeResultados.add(resultado.getString("cidade_destino"));
            }                
            
        }catch(SQLException ex){
            Logger.getLogger(VooPassagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Erro: " + ex.getMessage());
        }
        
        return cidadeResultados;
    }
    
    public ArrayList<Integer> consultaAssentosOcupados(String cidadeOrigem, String cidadeDestino, LocalTime horarioPartida){
        ArrayList<Integer> assentosResultado = new ArrayList<>();
        
        String sql = "SELECT p.num_assento FROM empresa.voo AS v JOIN empresa.passagem AS p ON v.num_voo = p.num_voo WHERE v.cidade_origem=? AND v.cidade_destino=? AND v.horario_partida=?";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            consulta.setString(1, cidadeOrigem);
            consulta.setString(2, cidadeDestino);
            consulta.setObject(3, horarioPartida);
            
            ResultSet resultado = consulta.executeQuery();
            
            while(resultado.next()){
                assentosResultado.add(resultado.getInt("num_assento"));
            }
        }catch(SQLException ex){
            Logger.getLogger(VooPassagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Erro: " + ex.getMessage());
        }
        
        return assentosResultado;
    }
    
    public ArrayList<LocalTime> consultaHorariosVoo(String cidadeOrigem, String cidadeDestino){
        ArrayList<LocalTime> horarioResult = new ArrayList<>();
        
        String sql = "SELECT horario_partida FROM empresa.voo WHERE cidade_origem=? AND cidade_destino=?";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            consulta.setString(1, cidadeOrigem);
            consulta.setString(2, cidadeDestino);
            
            ResultSet resultado = consulta.executeQuery();
            
            while(resultado.next()){
                java.sql.Time horarioBanco = resultado.getTime("horario_partida");
                horarioResult.add(horarioBanco.toLocalTime());
            }
        }catch(SQLException ex){
            Logger.getLogger(VooPassagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Erro: " + ex.getMessage());
        }
        
        return horarioResult;
    }
    
    public boolean inserePassagem(Passagem passagem){
        String sql = "INSERT INTO empresa.passagem (num_assento, num_voo, cliente_cpf, preco, origem, partida, tempo_trajeto) "
           + "SELECT "
           + "  ?, "                            
           + "  v.num_voo, "                     
           + "  ?, "                             
           + "  350, "                           
           + "  v.cidade_origem, "               
           + "  (v.data + v.horario_partida), "  
           + "  (v.horario_chegada - v.horario_partida) " 
           + "FROM empresa.voo v "
           + "WHERE v.cidade_origem = ? "        
           + "  AND v.cidade_destino = ? "       
           + "  AND v.horario_partida = ?";
        
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            consulta.setInt(1, passagem.getNumAssento());
            consulta.setString(2, passagem.getClienteCpf());
            consulta.setString(3, passagem.getOrigem());
            consulta.setString(4, passagem.getDestino());
            consulta.setObject(5, passagem.getHorarioPartida());
            
            int resultado = consulta.executeUpdate();
            if(resultado>0) return true;
            
        }catch(SQLException ex){
            Logger.getLogger(VooPassagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Erro: " + ex.getMessage());
        }
        return false;
    }
    
    public ArrayList<Passagem> buscarPassagens(String cpf){
        ArrayList<Passagem> passagensResult = new ArrayList<>();
        
        String sql = "SELECT P.num_assento, P.num_voo, P.cliente_cpf, P.preco, V.cidade_origem, V.cidade_destino, P.partida, horario_chegada "
            + "FROM empresa.passagem AS P JOIN empresa.voo AS V ON P.num_voo = V.num_voo WHERE P.cliente_cpf = ?";
                
        try(PreparedStatement consulta = c.prepareStatement(sql)){
            consulta.setString(1, cpf);
            
            ResultSet resultado = consulta.executeQuery();
            
            while(resultado.next()){
                Passagem tempPassagem = new Passagem(resultado.getInt("num_assento"), resultado.getInt("num_voo"), 
                        resultado.getString("cliente_cpf"), resultado.getDouble("preco"), 
                        resultado.getString("cidade_origem"), resultado.getString("cidade_destino"), 
                        (resultado.getTimestamp("partida")).toLocalDateTime(), (resultado.getTime("horario_chegada")).toLocalTime() );
                
                passagensResult.add(tempPassagem);
            }
            
        }catch(SQLException ex){
            Logger.getLogger(VooPassagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Erro: " + ex.getMessage());
        }
        
        return passagensResult;
    }
}
