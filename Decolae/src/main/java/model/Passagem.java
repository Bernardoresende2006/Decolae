
package model;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class Passagem {
    private int numAssento;
    private int numVoo;
    private String clienteCpf;
    private double preco;
    private String origem;
    private String destino;
    private LocalDateTime horarioDataPartida;
    private LocalTime horarioPartida;
    private LocalTime horarioChegada;
    
    public Passagem(){}
    
    public Passagem(int numAssento, int numVoo, String clienteCpf, double preco, String origem, LocalDateTime horarioDataPartida){
        this.numAssento = numAssento;
        this.numVoo = numVoo;
        this.clienteCpf = clienteCpf;
        this.preco = preco;
        this.origem = origem;
        this.horarioDataPartida = horarioDataPartida;
    }
    
    public Passagem(int numAssento, int numVoo, String clienteCpf, double preco, String origem, String destino, LocalDateTime horarioDataPartida, LocalTime hChegada){
        this.numAssento = numAssento;
        this.numVoo = numVoo;
        this.clienteCpf = clienteCpf;
        this.preco = preco;
        this.origem = origem;
        this.destino = destino;
        this.horarioDataPartida = horarioDataPartida;
        this.horarioChegada = hChegada;
    }
    
    public Passagem(int numAssento, String clienteCpf, String origem, String destino, LocalTime horarioPartida){
        this.numAssento = numAssento;
        this.clienteCpf = clienteCpf;
        this.origem = origem;
        this.destino = destino;
        this.horarioPartida = horarioPartida;        
    }

    public int getNumAssento() {
        return numAssento;
    }

    public int getNumVoo() {
        return numVoo;
    }

    public String getClienteCpf() {
        return clienteCpf;
    }

    public double getPreco() {
        return preco;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getPartida() {
        return horarioDataPartida;
    }

    public LocalTime getChegada() {
        return horarioChegada;
    }

    public void setNumAssento(int numAssento) {
        this.numAssento = numAssento;
    }

    public void setNumVoo(int numVoo) {
        this.numVoo = numVoo;
    }

    public void setClienteCpf(String clienteCpf) {
        this.clienteCpf = clienteCpf;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setPartida(LocalDateTime partida) {
        this.horarioDataPartida = partida;
    }

    public void setChegada(LocalTime chegada) {
        this.horarioChegada = chegada;
    }

    public LocalTime getHorarioPartida() {
        return horarioPartida;
    }

    public void setHorarioPartida(LocalTime horarioPartida) {
        this.horarioPartida = horarioPartida;
    }    
}
