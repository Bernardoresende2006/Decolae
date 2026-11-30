
package control;

import DAO.VooPassagemDAO;
import java.time.LocalTime;
import java.util.ArrayList;
import model.Passagem;


public class VooPassagemControl {
    
    private VooPassagemDAO dao; 
    
    public VooPassagemControl(){
        this.dao = new VooPassagemDAO();
    }
    
    public ArrayList<String> procuraOrigemDestino(){
        return dao.consultaOrigemDestinoVoos();
    }
    
    public ArrayList<Integer> procuraAssentosOcupados(String cidadeOrigem, String cidadeDestino, LocalTime horario){
        return dao.consultaAssentosOcupados(cidadeOrigem, cidadeDestino, horario);
    }
    
    public ArrayList<LocalTime> procuraHorariosVoo(String cidadeOrigem, String cidadeDestino){
        return dao.consultaHorariosVoo(cidadeOrigem, cidadeDestino);
    }
    
    public boolean inserePassagemControl(Passagem passagem){
        return dao.inserePassagem(passagem);
    }
    
    public boolean verificaDadosCompra(String cvv, String titular, String nCartao){
        if(cvv == null || cvv.trim().isEmpty() || titular == null || titular.trim().isEmpty() || nCartao == null || nCartao.trim().isEmpty()) return false;
        
        try {
            Integer.parseInt(cvv.trim());
            Integer.parseInt(nCartao.trim());
        } catch (NumberFormatException e) {
            return false;
        }
        
        return true;
    }
    
    public ArrayList<Passagem> buscarPassagensCliente(String cpf){
        if(cpf != null || !cpf.trim().isEmpty()){
            return dao.buscarPassagens(cpf);
        }
        
        return null;
    }
    
    
}
