/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import control.VooControl;
import control.VooPassagemControl;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import model.Voo;
import net.miginfocom.swing.MigLayout;

/**
 *
 * @author lflea
 */
public class ConsultarVoosEscaladosPanel extends javax.swing.JPanel {

    private final Color FUNDO = new Color(11, 18, 32);
    private final Color FUNDO_CARD = new Color(23, 34, 53);
    private final Color AZUL = new Color(8, 126, 189);
    private final Color CIANO = new Color(56, 189, 248);
    private final Color BRANCO = Color.WHITE;
    private final Color CINZA = new Color(148, 163, 184);
    
    private FrameTelas frameTelas;
    private VooControl control;
    private ArrayList<Voo> voosBuscados;
    private DefaultListModel<String> voosDefaultModelList;
    
    
    public ConsultarVoosEscaladosPanel(FrameTelas frameTelas) {
        initComponents();
        inicializarComponentes(frameTelas);
        estilizarComponentes();
        minhasConfiguracoes();
    }
    
    private void inicializarComponentes(FrameTelas frameTelas) {
        this.frameTelas = frameTelas;
        
        this.control = new VooControl();
        this.voosBuscados = new ArrayList<>();
        this.voosDefaultModelList = new DefaultListModel<>();

        this.voosList.setModel(this.voosDefaultModelList);

        this.voltarBtn.addActionListener(e -> {
            if (this.frameTelas != null) {
                this.frameTelas.trocarTela("menuMembroPanel");
            }
        });
    }
    
    private void minhasConfiguracoes() {
        this.setLayout(new MigLayout("fill, insets 24 48 24 48", "[grow]", "[][grow][]"));
        this.removeAll();

        JPanel topoPanel = new JPanel(new MigLayout("fillx, insets 0"));
        topoPanel.setOpaque(false);
        topoPanel.add(this.jLabel1, "center");
        this.add(topoPanel, "growx, wrap, gapbottom 12");

        JPanel centroPanel = new JPanel(new MigLayout("fill, insets 0, gapx 32", "[42%, grow][58%, grow]", "[grow]"));
        centroPanel.setOpaque(false);

        JPanel listaContainer = new JPanel(new MigLayout("fill, insets 0", "[grow]", "[][grow]"));
        listaContainer.setOpaque(false);
        listaContainer.add(criarTituloSecao("Selecione um voo"), "wrap, gapbottom 6");
        listaContainer.add(this.jScrollPane1, "grow");

        JPanel detalhesCard = new JPanel(new MigLayout("fillx, wrap 2, insets 24 28 24 28, gapx 16, gapy 4", "[grow][grow]"));
        detalhesCard.putClientProperty("FlatLaf.style", "arc: 20; background: #172235; border: 1,1,1,1, #334155, 1, 20");

        JLabel subtituloDetalhes = new JLabel("Detalhes do Voo");
        subtituloDetalhes.setFont(new Font("SansSerif", Font.BOLD, 18));
        subtituloDetalhes.setForeground(CIANO);
        detalhesCard.add(subtituloDetalhes, "span 2, gapbottom 12");

        detalhesCard.add(criarLabelCampo("CPF do Administrador"));
        detalhesCard.add(criarLabelCampo("ID da Aeronave"));
        detalhesCard.add(this.jScrollPane6, "growx, h 46!, gapbottom 10");
        detalhesCard.add(this.jScrollPane7, "growx, h 46!, gapbottom 10");

        detalhesCard.add(criarLabelCampo("Origem"));
        detalhesCard.add(criarLabelCampo("Destino"));
        detalhesCard.add(this.jScrollPane9, "growx, h 46!, gapbottom 10");
        detalhesCard.add(this.jScrollPane10, "growx, h 46!, gapbottom 10");

        detalhesCard.add(criarLabelCampo("Data do Voo"), "span 2");
        detalhesCard.add(this.jScrollPane8, "span 2, growx, h 46!, gapbottom 10");

        detalhesCard.add(criarLabelCampo("Horário de Partida"));
        detalhesCard.add(criarLabelCampo("Horário de Chegada"));
        detalhesCard.add(this.jScrollPane11, "growx, h 46!");
        detalhesCard.add(this.jScrollPane12, "growx, h 46!");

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
    
    private void estilizarComponentes() {
        this.setBackground(FUNDO);

        this.jLabel1.setFont(new Font("SansSerif", Font.BOLD, 30));
        this.jLabel1.setForeground(BRANCO);
        this.jLabel1.setText("<html>Voos <font color='#38BDF8'>Escalados</font></html>");

        this.voosList.setBackground(FUNDO_CARD);
        this.voosList.setForeground(BRANCO);
        this.voosList.setFont(new Font("Segoe UI", Font.BOLD, 14));
        this.voosList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.voosList.setFixedCellHeight(42);
        this.voosList.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        this.voosList.putClientProperty(
            "FlatLaf.style",
            "selectionBackground: #0284C7; selectionForeground: #FFFFFF; selectionArc: 10"
        );

        this.jScrollPane1.setBackground(FUNDO_CARD);
        this.jScrollPane1.getViewport().setBackground(FUNDO_CARD);
        this.jScrollPane1.putClientProperty(
            "FlatLaf.style",
            "arc: 16; border: 1,1,1,1, #334155, 1, 16"
        );

        estilizarCampoDetalhe(this.jScrollPane6, this.admCpfTArea);
        estilizarCampoDetalhe(this.jScrollPane7, this.idAeronaveTArea);
        estilizarCampoDetalhe(this.jScrollPane8, this.dataTArea);
        estilizarCampoDetalhe(this.jScrollPane9, this.origemTArea);
        estilizarCampoDetalhe(this.jScrollPane10, this.destinoTArea);
        estilizarCampoDetalhe(this.jScrollPane11, this.horaPartidaTArea);
        estilizarCampoDetalhe(this.jScrollPane12, this.horaChegadaTArea);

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
    
    public void carregarVoosEscalados(){
        this.voosBuscados.clear();
        this.voosDefaultModelList.removeAllElements();
        limparCamposTextArea();
        
        this.voosBuscados = this.control.buscarVoosEscalados(this.frameTelas.getUsuario().getCpf());
        
        if(this.voosBuscados != null && !this.voosBuscados.isEmpty()){
            for(Voo v : this.voosBuscados){
                String voosDefaultModelList = "Voo n° " + v.getNumVoo() + " [" + v.getOrigem() + " ---> " + v.getDestino() + "]";
                this.voosDefaultModelList.addElement(voosDefaultModelList);
            }
        }
    }
    
    private void limparCamposTextArea(){
        this.admCpfTArea.setText("");
        this.idAeronaveTArea.setText("");
        this.dataTArea.setText("");
        this.origemTArea.setText("");
        this.destinoTArea.setText("");
        this.horaPartidaTArea.setText("");
        this.horaChegadaTArea.setText("");
        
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
        voosList = new javax.swing.JList<>();
        voltarBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        admCpfTArea = new javax.swing.JTextArea();
        jScrollPane7 = new javax.swing.JScrollPane();
        idAeronaveTArea = new javax.swing.JTextArea();
        jScrollPane8 = new javax.swing.JScrollPane();
        dataTArea = new javax.swing.JTextArea();
        jScrollPane9 = new javax.swing.JScrollPane();
        origemTArea = new javax.swing.JTextArea();
        jScrollPane10 = new javax.swing.JScrollPane();
        destinoTArea = new javax.swing.JTextArea();
        jScrollPane11 = new javax.swing.JScrollPane();
        horaPartidaTArea = new javax.swing.JTextArea();
        jScrollPane12 = new javax.swing.JScrollPane();
        horaChegadaTArea = new javax.swing.JTextArea();

        voosList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                voosListValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(voosList);

        voltarBtn.setText("Voltar");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Voos Escalados");

        admCpfTArea.setColumns(20);
        admCpfTArea.setRows(5);
        jScrollPane6.setViewportView(admCpfTArea);

        idAeronaveTArea.setColumns(20);
        idAeronaveTArea.setRows(5);
        jScrollPane7.setViewportView(idAeronaveTArea);

        dataTArea.setColumns(20);
        dataTArea.setRows(5);
        jScrollPane8.setViewportView(dataTArea);

        origemTArea.setColumns(20);
        origemTArea.setRows(5);
        jScrollPane9.setViewportView(origemTArea);

        destinoTArea.setColumns(20);
        destinoTArea.setRows(5);
        jScrollPane10.setViewportView(destinoTArea);

        horaPartidaTArea.setColumns(20);
        horaPartidaTArea.setRows(5);
        jScrollPane11.setViewportView(horaPartidaTArea);

        horaChegadaTArea.setColumns(20);
        horaChegadaTArea.setRows(5);
        jScrollPane12.setViewportView(horaChegadaTArea);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(voltarBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(387, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 352, Short.MAX_VALUE))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(voltarBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void voosListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_voosListValueChanged
        int i = this.voosList.getSelectedIndex();
        if(i != -1){
            Voo tempVoo = this.voosBuscados.get(i);
            this.admCpfTArea.setText(tempVoo.getAdmCpf());
            this.idAeronaveTArea.setText(tempVoo.getIdAeronave()+"");
            this.dataTArea.setText(tempVoo.getData()+"");
            this.origemTArea.setText(tempVoo.getOrigem());
            this.destinoTArea.setText(tempVoo.getDestino());
            this.horaPartidaTArea.setText(tempVoo.getHoraPartida()+"");
            this.horaChegadaTArea.setText(tempVoo.getHoraChegada()+"");
        }
    }//GEN-LAST:event_voosListValueChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea admCpfTArea;
    private javax.swing.JTextArea dataTArea;
    private javax.swing.JTextArea destinoTArea;
    private javax.swing.JTextArea horaChegadaTArea;
    private javax.swing.JTextArea horaPartidaTArea;
    private javax.swing.JTextArea idAeronaveTArea;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTextArea origemTArea;
    private javax.swing.JButton voltarBtn;
    private javax.swing.JList<String> voosList;
    // End of variables declaration//GEN-END:variables
}
