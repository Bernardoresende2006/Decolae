/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import DAO.ClienteDAO;

/**
 *
 * @author rot-civ
 */
public class ClienteControl {
    
    private ClienteDAO dao;
    
    public ClienteControl(){
        this.dao = new ClienteDAO();
    }
    
    public boolean cadastrarCliente(String clienteCpf){
        
        return dao.salvar(clienteCpf);
    }
    
    
}
