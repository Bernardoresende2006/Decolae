/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import net.miginfocom.swing.MigLayout;
import model.Passagem;
import control.VooPassagemControl;

/**
 *
 * @author lflea
 */
public class PassagensPanel extends javax.swing.JPanel {
    
    private final Color FUNDO = new Color(11, 18, 32);
    private final Color FUNDO_CARD = new Color(23, 34, 53);
    private final Color AZUL = new Color(8, 126, 189);
    private final Color CIANO = new Color(56, 189, 248);
    private final Color BRANCO = Color.WHITE;
    private final Color CINZA = new Color(148, 163, 184);
    
    private VooPassagemControl control;
    private FrameTelas frameTelas;
    private JButton voltarBtn;
    private ArrayList<Passagem> passagensBuscadas;
    private DefaultListModel<String> passagensDefaultModelList;
    
    public PassagensPanel(FrameTelas frameTelas) {
        initComponents();
        inicializacaoVariaveis(frameTelas);
        estilizarComponentes();
        minhasConfiguracoes();
    }

    private void inicializacaoVariaveis(FrameTelas frameTelas) {
        this.control = new VooPassagemControl();
        
        this.frameTelas = frameTelas;
        this.voltarBtn = new JButton("Voltar");
        
        this.passagensBuscadas = new ArrayList<>();
        this.passagensDefaultModelList = new DefaultListModel<>();
    }
    
    private void estilizarComponentes() {
        this.setBackground(FUNDO);

        this.passagensLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        this.passagensLabel.setForeground(BRANCO);
        this.passagensLabel.setText("<html>Passagens <font color='#38BDF8'>Compradas</font></html>");

        this.passagensList.setBackground(FUNDO_CARD);
        this.passagensList.setForeground(BRANCO);
        this.passagensList.setFont(new Font("Segoe UI", Font.BOLD, 14));
        this.passagensList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.passagensList.setFixedCellHeight(42);
        this.passagensList.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        this.passagensList.putClientProperty(
            "FlatLaf.style",
            "selectionBackground: #0284C7; selectionForeground: #FFFFFF; selectionArc: 10"
        );

        this.jScrollPane1.setBackground(FUNDO_CARD);
        this.jScrollPane1.getViewport().setBackground(FUNDO_CARD);
        this.jScrollPane1.putClientProperty(
            "FlatLaf.style",
            "arc: 16; border: 1,1,1,1, #334155, 1, 16"
        );

        estilizarCampoDetalhe(this.jScrollPane3, this.origemDestinoTArea);
        estilizarCampoDetalhe(this.jScrollPane7, this.numVooTArea);
        estilizarCampoDetalhe(this.jScrollPane2, this.portaoTArea);
        estilizarCampoDetalhe(this.jScrollPane5, this.horarioPartidaTArea);
        estilizarCampoDetalhe(this.jScrollPane4, this.horarioChegadaTArea);
        estilizarCampoDetalhe(this.jScrollPane6, this.numAssentoTArea);
        estilizarCampoDetalhe(this.jScrollPane8, this.precoTArea);

        this.voltarBtn.setBackground(AZUL);
        this.voltarBtn.setForeground(BRANCO);
        this.voltarBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        this.voltarBtn.setFocusPainted(false);
        this.voltarBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        this.voltarBtn.putClientProperty(
            "FlatLaf.style",
            "arc: 12; background: #087EBD; foreground: #FFFFFF; " +
            "hoverBackground: #1EA0DC; pressedBackground: #075985; borderWidth: 0"
        );
        this.voltarBtn.addActionListener(e -> {
            this.frameTelas.trocarTela("menuClientePanel");
        });
    }

    private void estilizarCampoDetalhe(JScrollPane scroll, JTextArea area) {
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setRows(1);
        area.setBackground(FUNDO_CARD);
        area.setForeground(BRANCO);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        area.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        scroll.setBackground(FUNDO_CARD);
        scroll.getViewport().setBackground(FUNDO_CARD);
        scroll.putClientProperty(
            "FlatLaf.style",
            "arc: 12; border: 1,1,1,1, #334155, 1, 12"
        );
    }

    private void minhasConfiguracoes() {
        this.passagensList.setModel(this.passagensDefaultModelList);
        
        this.setLayout(new MigLayout("fill, insets 24 48 24 48", "[grow]", "[][grow][]"));
        this.removeAll();

        JPanel topoPanel = new JPanel(new MigLayout("fillx, insets 0"));
        topoPanel.setOpaque(false);
        topoPanel.add(this.passagensLabel, "center");
        this.add(topoPanel, "growx, wrap, gapbottom 12");

        JPanel centroPanel = new JPanel(new MigLayout("fill, insets 0, gapx 32", "[42%, grow][58%, grow]", "[grow]"));
        centroPanel.setOpaque(false);

        JPanel listaContainer = new JPanel(new MigLayout("fill, insets 0", "[grow]", "[][grow]"));
        listaContainer.setOpaque(false);
        listaContainer.add(criarTituloSecao("Selecione uma passagem"), "wrap, gapbottom 6");
        listaContainer.add(this.jScrollPane1, "grow");

        JPanel detalhesCard = new JPanel(new MigLayout("fillx, wrap 2, insets 24 28 24 28, gapx 16, gapy 4", "[grow][grow]"));
        detalhesCard.putClientProperty("FlatLaf.style", "arc: 20; background: #172235; border: 1,1,1,1, #334155, 1, 20");

        JLabel subtituloDetalhes = new JLabel("Detalhes do Voo");
        subtituloDetalhes.setFont(new Font("SansSerif", Font.BOLD, 18));
        subtituloDetalhes.setForeground(CIANO);
        detalhesCard.add(subtituloDetalhes, "span 2, gapbottom 12");

        detalhesCard.add(criarLabelCampo("Origem / Destino"), "span 2");
        detalhesCard.add(this.jScrollPane3, "span 2, growx, h 46!, gapbottom 10");

        detalhesCard.add(criarLabelCampo("Número do Voo"));
        detalhesCard.add(criarLabelCampo("Portão de Embarque"));
        detalhesCard.add(this.jScrollPane7, "growx, h 46!, gapbottom 10");
        detalhesCard.add(this.jScrollPane2, "growx, h 46!, gapbottom 10");

        detalhesCard.add(criarLabelCampo("Horário de Partida"));
        detalhesCard.add(criarLabelCampo("Horário de Chegada"));
        detalhesCard.add(this.jScrollPane5, "growx, h 46!, gapbottom 10");
        detalhesCard.add(this.jScrollPane4, "growx, h 46!, gapbottom 10");

        detalhesCard.add(criarLabelCampo("Número do Assento"));
        detalhesCard.add(criarLabelCampo("Preço da Passagem"));
        detalhesCard.add(this.jScrollPane6, "growx, h 46!");
        detalhesCard.add(this.jScrollPane8, "growx, h 46!");

        centroPanel.add(listaContainer, "grow");
        centroPanel.add(detalhesCard, "grow");
        this.add(centroPanel, "grow, wrap, gapbottom 16");

        JPanel rodapePanel = new JPanel(new MigLayout("fillx, insets 0"));
        rodapePanel.setOpaque(false);
        rodapePanel.add(this.voltarBtn, "left, w 130!, h 42!");
        this.add(rodapePanel, "growx");

        this.revalidate();
        this.repaint();
    }

    private JLabel criarTituloSecao(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 15));
        label.setForeground(CINZA);
        return label;
    }

    private JLabel criarLabelCampo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(CINZA);
        return label;
    }
    
    public void carregarPassagens(){
        this.passagensBuscadas.clear();
        this.passagensDefaultModelList.removeAllElements();
        limparCamposTextArea();
        
        this.passagensBuscadas = this.control.buscarPassagensCliente(this.frameTelas.getUsuario().getCpf());
        
        if(this.passagensBuscadas != null && !this.passagensBuscadas.isEmpty()){
            for(Passagem p : this.passagensBuscadas){
                String infoPassagem = "Passagem [" + p.getOrigem() + " ---> " + p.getDestino()+ "]";
                this.passagensDefaultModelList.addElement(infoPassagem);
            }
        }
    }
    
    private void limparCamposTextArea(){
        this.origemDestinoTArea.setText("");
        this.numVooTArea.setText("");
        this.portaoTArea.setText("");
        this.horarioChegadaTArea.setText("");
        this.horarioPartidaTArea.setText("");
        this.numAssentoTArea.setText("");
        this.precoTArea.setText("");
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        passagensList = new javax.swing.JList<>();
        passagensLabel = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        portaoTArea = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        origemDestinoTArea = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        horarioChegadaTArea = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        horarioPartidaTArea = new javax.swing.JTextArea();
        jScrollPane6 = new javax.swing.JScrollPane();
        numAssentoTArea = new javax.swing.JTextArea();
        jScrollPane7 = new javax.swing.JScrollPane();
        numVooTArea = new javax.swing.JTextArea();
        jScrollPane8 = new javax.swing.JScrollPane();
        precoTArea = new javax.swing.JTextArea();

        setBackground(new java.awt.Color(255, 255, 255));

        passagensList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                passagensListValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(passagensList);

        passagensLabel.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        passagensLabel.setText("Passagens Compradas");

        portaoTArea.setColumns(20);
        portaoTArea.setRows(5);
        jScrollPane2.setViewportView(portaoTArea);

        origemDestinoTArea.setColumns(20);
        origemDestinoTArea.setRows(5);
        jScrollPane3.setViewportView(origemDestinoTArea);

        horarioChegadaTArea.setColumns(20);
        horarioChegadaTArea.setRows(5);
        jScrollPane4.setViewportView(horarioChegadaTArea);

        horarioPartidaTArea.setColumns(20);
        horarioPartidaTArea.setRows(5);
        jScrollPane5.setViewportView(horarioPartidaTArea);

        numAssentoTArea.setColumns(20);
        numAssentoTArea.setRows(5);
        jScrollPane6.setViewportView(numAssentoTArea);

        numVooTArea.setColumns(20);
        numVooTArea.setRows(5);
        jScrollPane7.setViewportView(numVooTArea);

        precoTArea.setColumns(20);
        precoTArea.setRows(5);
        jScrollPane8.setViewportView(precoTArea);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(460, 460, 460)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(passagensLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(128, 128, 128)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(106, 106, 106))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(passagensLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(7, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void passagensListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_passagensListValueChanged
        int i = this.passagensList.getSelectedIndex();
        if(i != -1){
            Passagem tempPassagem = this.passagensBuscadas.get(i);
            this.origemDestinoTArea.setText(tempPassagem.getOrigem() + " ---> " + tempPassagem.getDestino());
            this.numVooTArea.setText(tempPassagem.getNumVoo()+"");
            this.portaoTArea.setText(tempPassagem.getNumVoo()+"");
            this.horarioPartidaTArea.setText(tempPassagem.getPartida()+"");
            this.horarioChegadaTArea.setText(tempPassagem.getChegada()+"");
            this.numAssentoTArea.setText(tempPassagem.getNumAssento()+"");
            this.precoTArea.setText(tempPassagem.getPreco()+"");
        }
    }//GEN-LAST:event_passagensListValueChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea horarioChegadaTArea;
    private javax.swing.JTextArea horarioPartidaTArea;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTextArea numAssentoTArea;
    private javax.swing.JTextArea numVooTArea;
    private javax.swing.JTextArea origemDestinoTArea;
    private javax.swing.JLabel passagensLabel;
    private javax.swing.JList<String> passagensList;
    private javax.swing.JTextArea portaoTArea;
    private javax.swing.JTextArea precoTArea;
    // End of variables declaration//GEN-END:variables
}
