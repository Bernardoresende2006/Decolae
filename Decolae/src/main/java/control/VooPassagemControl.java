
package control;

import DAO.VooPassagemDAO;
import java.time.LocalTime;
import java.util.ArrayList;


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
    
    public boolean inserePassagemControl(int numAssento, String clienteCpf, String origem, String destino, LocalTime horarioPartida){
        return dao.inserePassagem(numAssento, clienteCpf, origem, destino, horarioPartida);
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
}
