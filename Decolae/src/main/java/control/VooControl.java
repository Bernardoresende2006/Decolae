/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import DAO.VooDAO;
import java.util.List;
import model.Aeronave;
import model.Funcionario;
import model.Trajeto;
import model.Voo;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Arrays;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.Comparator;
import java.util.ArrayList;

public class VooControl {

    public static final String PILOTO = "Piloto";
    public static final String COPILOTO = "Copiloto";
    public static final String COMISSARIO = "Comissário de Bordo";
    private static final int ASSENTOS_INICIAIS = 102;
    private static final int INTERVALO_MINIMO_AERONAVE_HORAS = 8; 
    private static final int JANELA_DISPONIVEL_HORAS = 12;
    private static final int DESCANSO_HORAS = 36;
    private PessoaControl pessoaControl; 

    private VooDAO dao;
    private AeronaveControl aeronaveControl;

    public VooControl() {
        this.dao = new VooDAO();
        this.aeronaveControl = new AeronaveControl();
        this.pessoaControl = new PessoaControl();
    }

    public List<Voo> todosVoos() {
        return dao.listarTodos();
    }

    public List<Trajeto> todosTrajetos() {
        return dao.listarTrajetos();
    }

    public List<Aeronave> todasAeronaves() {
        return aeronaveControl.todasAeronaves();
    }

    public List<Funcionario> pilotos() {
        return dao.listarFuncionariosPorCargo(PILOTO);
    }

    public List<Funcionario> copilotos() {
        return dao.listarFuncionariosPorCargo(COPILOTO);
    }

    public List<Funcionario> comissarios() {
        return dao.listarFuncionariosPorCargo(COMISSARIO);
    }
    
    public List<Funcionario> pilotosDisponiveis(LocalDate data, Trajeto t, int numVooIgnorar) {
        return filtrarDisponiveis(pilotos(), data, t, numVooIgnorar);
    }

    public List<Funcionario> copilotosDisponiveis(LocalDate data, Trajeto t, int numVooIgnorar) {
        return filtrarDisponiveis(copilotos(), data, t, numVooIgnorar);
    }

    public List<Funcionario> comissariosDisponiveis(LocalDate data, Trajeto t, int numVooIgnorar) {
        return filtrarDisponiveis(comissarios(), data, t, numVooIgnorar);
    }

    private String validarCargo(String cpf, String cargoEsperado, String nomeFuncao) {
    String cargo = pessoaControl.verificaCargo(cpf);

    if (cargo == null || !cargo.equalsIgnoreCase(cargoEsperado)) {
        return "O funcionário escolhido como " + nomeFuncao + " não possui esse cargo";
    }
    return "OK";
}

    private String validarDados(Voo v, boolean edicao) {

        if (v == null) return "Dados inválidos";
        
        String[] equipe = {v.getPilotoCpf(), v.getCopilotoCpf(), v.getComissario1Cpf(), v.getComissario2Cpf()};

        if (v.getNumVoo() <= 0) return "Número do voo inválido";

        if (v.getOrigem() == null || v.getDestino() == null
                || v.getHoraPartida() == null || v.getHoraChegada() == null) {
            return "Selecione um trajeto";
        }

        if (v.getIdAeronave() <= 0) return "Selecione uma aeronave";

        if (v.getData() == null) return "Informe a data do voo";

        if (v.getData().isBefore(LocalDate.now())) return "A data do voo não pode estar no passado";

        if (v.getAdmCpf() == null || v.getAdmCpf().trim().isEmpty()) return "Administrador não identificado";

        for (String cpf : equipe) {
            if (cpf == null || cpf.trim().isEmpty()) {
                return "O voo precisa de piloto, copiloto e dois comissários";
            }
        }

        if (new HashSet<>(Arrays.asList(equipe)).size() < 4) {  
            return "A mesma pessoa não pode ocupar duas posições no voo";
        }

        String r = validarCargo(v.getPilotoCpf(), PILOTO, "piloto");
        if (!r.equals("OK")) return r;

        r = validarCargo(v.getCopilotoCpf(), COPILOTO, "copiloto");
        if (!r.equals("OK")) return r;

        r = validarCargo(v.getComissario1Cpf(), COMISSARIO, "comissário 1");
        if (!r.equals("OK")) return r;

        r = validarCargo(v.getComissario2Cpf(), COMISSARIO, "comissário 2");
        if (!r.equals("OK")) return r;

        if (!edicao && dao.existeNumVoo(v.getNumVoo())) return "Já existe um voo com esse número";
        if (edicao && !dao.existeNumVoo(v.getNumVoo())) return "O voo não existe mais";

        r = validarDisponibilidadeAeronave(v);
        if (!r.equals("OK")) return r;
        
        String[] cpfsEquipe = {v.getPilotoCpf(), v.getCopilotoCpf(), v.getComissario1Cpf(), v.getComissario2Cpf()};
        String[] funcoes = {"piloto", "copiloto", "comissário 1", "comissário 2"};

        for (int i = 0; i < cpfsEquipe.length; i++) {
            r = validarEscalaTripulante(cpfsEquipe[i], funcoes[i], v);
            if (!r.equals("OK")) return r;
        }

        return "OK";
    }

    public String cadastrarVoo(Voo voo) {

        String resposta = validarDados(voo, false);

        if (resposta.equals("OK")) {
            voo.setAssentosDisponiveis(ASSENTOS_INICIAIS);

            if (dao.salvar(voo)) return "Voo cadastrado.";
            return "Erro ao cadastrar voo.";
        }

        return resposta;
    }
    
    public Voo buscarVoo(int numVoo) {
        Voo v = dao.buscarPorNumero(numVoo);
        if (v == null) return null;

        for (Funcionario f : dao.listarTripulacao(numVoo)) {
            String cargo = f.getCargo();

            if (PILOTO.equalsIgnoreCase(cargo)) {
                v.setPilotoCpf(f.getCpf());
            } else if (COPILOTO.equalsIgnoreCase(cargo)) {
                v.setCopilotoCpf(f.getCpf());
            } else if (COMISSARIO.equalsIgnoreCase(cargo)) {
                if (v.getComissario1Cpf() == null) v.setComissario1Cpf(f.getCpf());
                else v.setComissario2Cpf(f.getCpf());
            }
        }
        return v;
    }

    public String atualizarVoo(Voo voo) {

        String resposta = validarDados(voo, true);
        if (!resposta.equals("OK")) return resposta;

        if (dao.contarPassagens(voo.getNumVoo()) > 0) {
            return "Este voo já tem passagens vendidas e não pode ser alterado.";
        }

        if (dao.atualizar(voo)) return "Voo atualizado.";
        return "Erro ao atualizar voo.";
    }

    public String excluirVoo(int numVoo) {

        if (numVoo <= 0) return "Voo inválido";

        if (dao.contarPassagens(numVoo) > 0) {
            return "Este voo já tem passagens vendidas e não pode ser excluído.";
        }

        if (dao.excluir(numVoo)) return "Voo excluído.";
        return "Não foi possível excluir o voo.";
    }
    
    private LocalDateTime[] periodoDoVoo(LocalDate data, LocalTime partida, LocalTime chegada) {
        LocalDateTime inicio = LocalDateTime.of(data, partida);
        LocalDateTime fim = LocalDateTime.of(data, chegada);
        if (!chegada.isAfter(partida)) fim = fim.plusDays(1);
        return new LocalDateTime[]{inicio, fim};
    }

        public List<Aeronave> aeronavesDisponiveis(LocalDate data, Trajeto trajeto, int numVooIgnorar) {
        if (data == null || trajeto == null) return new java.util.ArrayList<>();

        LocalDateTime[] p = periodoDoVoo(data, trajeto.getHoraPartida(), trajeto.getHoraChegada());

        return dao.listarAeronavesLivres(p[0].minusHours(INTERVALO_MINIMO_AERONAVE_HORAS),
                                         p[1].plusHours(INTERVALO_MINIMO_AERONAVE_HORAS),
                                         numVooIgnorar);
    }

    private String validarDisponibilidadeAeronave(Voo v) {
        Trajeto trajeto = new Trajeto(v.getOrigem(), v.getDestino(), v.getHoraPartida(), v.getHoraChegada());

        for (Aeronave a : aeronavesDisponiveis(v.getData(), trajeto, v.getNumVoo())) {
            if (a.getIdAeronave() == v.getIdAeronave()) return "OK";
        }

        return "Esta aeronave possui outro voo muito próximo deste horário. "
             + "É necessário um intervalo mínimo de "
             + INTERVALO_MINIMO_AERONAVE_HORAS + " horas entre voos da mesma aeronave.";
    }
    
    private String validarEscalaTripulante(String cpf, String nomeFuncao, Voo v) {

        // voo n pode durar mais que a janela
        LocalDateTime[] pNovo = periodoDoVoo(v.getData(), v.getHoraPartida(), v.getHoraChegada());
        if (Duration.between(pNovo[0], pNovo[1]).compareTo(Duration.ofHours(JANELA_DISPONIVEL_HORAS)) > 0) {
            return "O voo não pode durar mais de " + JANELA_DISPONIVEL_HORAS + " horas.";
        }

        // voos que o tripulante já tem + o voo novo
        List<Voo> voos = new ArrayList<>(dao.listarVoosDoFuncionario(cpf, v.getNumVoo()));
        voos.add(v);
        voos.sort(Comparator.comparing(x -> LocalDateTime.of(x.getData(), x.getHoraPartida())));

        LocalDateTime inicioJornada = null;
        LocalDateTime fimAnterior = null;
        Voo anterior = null;
        boolean jornadaTemNovo = false;

        for (Voo atual : voos) {
            LocalDateTime[] p = periodoDoVoo(atual.getData(), atual.getHoraPartida(), atual.getHoraChegada());

            if (anterior == null) {
                // primeiro voo: abre a jornada
                inicioJornada = p[0];
                jornadaTemNovo = (atual == v);
            } else {
                LocalDateTime fimJanela   = inicioJornada.plusHours(JANELA_DISPONIVEL_HORAS);
                LocalDateTime fimDescanso = fimJanela.plusHours(DESCANSO_HORAS);

                if (p[0].isBefore(fimAnterior)) {
                    if (atual == v || anterior == v) {
                        return "O " + nomeFuncao + " já está escalado no voo "
                             + (atual == v ? anterior.getNumVoo() : atual.getNumVoo())
                             + " nesse horário.";
                    }

                } else if (p[0].isBefore(fimJanela)) {
                    if (jornadaTemNovo || atual == v) {
                        if (!anterior.getDestino().equalsIgnoreCase(atual.getOrigem())) {
                            return "O " + nomeFuncao + " só pode seguir para outro voo dentro das "
                                 + JANELA_DISPONIVEL_HORAS + "h se ele sair de " + anterior.getDestino()
                                 + " (destino do voo " + anterior.getNumVoo() + ").";
                        }
                        if (p[1].isAfter(fimJanela)) {
                            return "O " + nomeFuncao + " não pode fazer o voo " + atual.getNumVoo()
                                 + ": ele terminaria depois das " + JANELA_DISPONIVEL_HORAS
                                 + "h de jornada.";
                        }
                    }
                    if (atual == v) jornadaTemNovo = true;

                } else if (p[0].isBefore(fimDescanso)) {
                    if (jornadaTemNovo || atual == v) {
                        return "O " + nomeFuncao + " está em descanso (" + DESCANSO_HORAS
                             + "h após a jornada de " + JANELA_DISPONIVEL_HORAS + "h).";
                    }

                } else {
                    // nova jornada
                    inicioJornada = p[0];
                    jornadaTemNovo = (atual == v);
                }
            }

            anterior = atual;
            fimAnterior = p[1];
        }

        return "OK";
    }
    
    private List<Funcionario> filtrarDisponiveis(List<Funcionario> todos, LocalDate data,
                                             Trajeto trajeto, int numVooIgnorar) {
        
        List<Funcionario> livres = new ArrayList<>();
        if (data == null || trajeto == null) return livres;

        Voo candidato = new Voo();
        candidato.setNumVoo(numVooIgnorar);
        candidato.setData(data);
        candidato.setOrigem(trajeto.getOrigem());
        candidato.setDestino(trajeto.getDestino());
        candidato.setHoraPartida(trajeto.getHoraPartida());
        candidato.setHoraChegada(trajeto.getHoraChegada());

        for (Funcionario f : todos) {
            if ("OK".equals(validarEscalaTripulante(f.getCpf(), "funcionário", candidato))) {
                livres.add(f);
            }
        }
        return livres;
    }


    
    public ArrayList<Voo> buscarVoosEscalados(String cpfMembro){
        if(cpfMembro != null && !cpfMembro.trim().isEmpty()){
            return this.dao.consultarVoosEscalados(cpfMembro);
        }
        
        return null;
    }

}
