/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import DAO.TrajetoDAO;
import control.TrajetoControl;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;

import model.Trajeto;
import net.miginfocom.swing.MigLayout;

public class TrajetoPanel extends javax.swing.JPanel {
    
    private FrameTelas frameTelas;
    private TrajetoControl control;
//    private List<Funcionario> listaFuncionarios;
    private Trajeto trajetoSelecionado;
//    private FuncionarioDialog funcionarioDialog;
//    private VerificarCPFDialog verifycpfDialog;
//    private CadastrarFuncDialog cadastrarFuncionarioDialog;
    
    private final Color FUNDO = new Color(11, 18, 32);
    private final Color FUNDO_CARD = new Color(23, 34, 53);
    private final Color FUNDO_HEADER = new Color(15, 23, 42);
    private final Color BRANCO = Color.WHITE;
    private final Color CINZA = new Color(148, 163, 184);
    
    public TrajetoPanel(FrameTelas frameTelas){
        this.frameTelas = frameTelas;
        initComponents();
//        inicializarVariaveis();
        this.control = new TrajetoControl(); 
        estilizarComponentes();
//        carregarFuncionarios();
    }
    
//    public void inicializarVariaveis(){
//        this.funcionarioDialog = new FuncionarioDialog(this.frameTelas, true);
//        this.verifycpfDialog = new VerificarCPFDialog(this.frameTelas, true);
//        this.cadastrarFuncionarioDialog = new CadastrarFuncDialog(this.frameTelas, true);
//    }
    
    public TrajetoPanel() {
        initComponents();
//        carregarFuncionarios();
    }
    
    public Trajeto getTrajetoSelecionado() {
        return this.trajetoSelecionado;
    }
    
    public void carregarFuncionarios(){
        TrajetoDAO dao = new TrajetoDAO();
//        ArrayList<Trajeto> funcionarios = dao.listarFuncionarios();
//        DefaultListModel<Trajeto> model = new DefaultListModel<>();
//        for (Funcionario f : funcionarios) {
//            model.addElement(f);
//        }

//        jList2.setModel(model);
    }
    
    private void estilizarComponentes() {
        this.setBackground(FUNDO);

        // Título principal no padrão das outras telas
        this.TituloTextPanel.setFont(new Font("SansSerif", Font.BOLD, 30));
        this.TituloTextPanel.setForeground(FUNDO);
        this.TituloTextPanel.setText("<html> <font color='#38BDF8'>Trajetos</font></html>");

        // Card principal
        this.jPanel1.setBackground(FUNDO_CARD);
        this.jPanel1.putClientProperty(
            "FlatLaf.style",
            "arc: 20; background: #172235; border: 1,1,1,1, #334155, 1, 20"
        );

        // Cabeçalho das colunas da lista
        this.jTextField1.setEditable(false);
        this.jTextField1.setFocusable(false);
        this.jTextField1.setBackground(FUNDO_HEADER);
        this.jTextField1.setForeground(CINZA);
        this.jTextField1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        this.jTextField1.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        this.jTextField1.putClientProperty(
            "FlatLaf.style",
            "arc: 12; background: #0F172A; border: 1,1,1,1, #334155, 1, 12"
        );

        // Lista de funcionários
        this.jList2.setBackground(FUNDO_CARD);
        this.jList2.setForeground(BRANCO);
        this.jList2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        this.jList2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.jList2.setFixedCellHeight(44);
        this.jList2.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        this.jList2.putClientProperty(
            "FlatLaf.style",
            "selectionBackground: #0284C7; selectionForeground: #FFFFFF; selectionArc: 10"
        );

        // ScrollPane da lista
        this.jScrollPane2.setBackground(FUNDO_CARD);
        this.jScrollPane2.getViewport().setBackground(FUNDO_CARD);
        this.jScrollPane2.putClientProperty(
            "FlatLaf.style",
            "arc: 16; border: 1,1,1,1, #334155, 1, 16"
        );

        // Botões no padrão FlatLaf
        estilizarBotao(this.VoltarButton, "#087EBD", "#1EA0DC", "#075985");
        estilizarBotao(this.EditarButton, "#087EBD", "#1EA0DC", "#075985");
        estilizarBotao(this.CadastrarFuncionarioButton, "#EA580C", "#F97316", "#C2410C");
        estilizarBotao(this.ExcluirFuncionarioButton, "#DC2626", "#EF4444", "#B91C1C");
    }

    private void estilizarBotao(javax.swing.JButton btn, String bg, String hover, String pressed) {
        btn.setForeground(BRANCO);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(
            "FlatLaf.style",
            "arc: 12; background: " + bg + "; foreground: #FFFFFF; " +
            "hoverBackground: " + hover + "; pressedBackground: " + pressed + "; borderWidth: 0"
        );
    }

    private void minhasConfiguracoes() {
        this.setLayout(new MigLayout("fill, insets 24 48 24 48", "[grow]", "[][grow][]"));
        this.removeAll();

        // Topo centralizado
        JPanel topoPanel = new JPanel(new MigLayout("fillx, insets 0"));
        topoPanel.setOpaque(false);
        topoPanel.add(this.TituloTextPanel, "center");
        this.add(topoPanel, "growx, wrap, gapbottom 14");

        // Card central com cabeçalho e lista
        this.jPanel1.removeAll();
        this.jPanel1.setLayout(new MigLayout("fill, insets 24 28 24 28", "[grow]", "[][][grow]"));

        JLabel subtituloLista = new JLabel("Selecione um funcionário para editar ou excluir");
        subtituloLista.setFont(new Font("SansSerif", Font.BOLD, 15));
        subtituloLista.setForeground(CINZA);

        this.jPanel1.add(subtituloLista, "wrap, gapbottom 8");
        this.jPanel1.add(this.jTextField1, "growx, h 38!, wrap, gapbottom 8");
        this.jPanel1.add(this.jScrollPane2, "grow");

        this.add(this.jPanel1, "grow, wrap, gapbottom 16");

        // Rodapé com Voltar à esquerda e ações à direita
        JPanel rodapePanel = new JPanel(new MigLayout("fillx, insets 0", "[][grow][][][]", "[]"));
        rodapePanel.setOpaque(false);
        rodapePanel.add(this.VoltarButton, "w 130!, h 42!");
        rodapePanel.add(new JLabel(), "growx");
        rodapePanel.add(this.EditarButton, "w 130!, h 42!, gapright 10");
        rodapePanel.add(this.ExcluirFuncionarioButton, "w 190!, h 42!, gapright 10");
        rodapePanel.add(this.CadastrarFuncionarioButton, "w 230!, h 42!");

        this.add(rodapePanel, "growx");

        this.revalidate();
        this.repaint();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TituloPanel = new javax.swing.JPanel();
        TituloTextPanel = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();
        jTextField1 = new javax.swing.JTextField();
        VoltarButton = new javax.swing.JButton();
        EditarButton = new javax.swing.JButton();
        CadastrarFuncionarioButton = new javax.swing.JButton();
        ExcluirFuncionarioButton = new javax.swing.JButton();

        TituloPanel.setBackground(new java.awt.Color(23, 34, 53));

        TituloTextPanel.setFont(new java.awt.Font("Noto Sans", 0, 40)); // NOI18N
        TituloTextPanel.setForeground(new java.awt.Color(255, 255, 255));
        TituloTextPanel.setText("Trajetos");

        javax.swing.GroupLayout TituloPanelLayout = new javax.swing.GroupLayout(TituloPanel);
        TituloPanel.setLayout(TituloPanelLayout);
        TituloPanelLayout.setHorizontalGroup(
            TituloPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TituloPanelLayout.createSequentialGroup()
                .addContainerGap(127, Short.MAX_VALUE)
                .addComponent(TituloTextPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(103, 103, 103))
        );
        TituloPanelLayout.setVerticalGroup(
            TituloPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TituloPanelLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(TituloTextPanel)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jList2.setFont(new java.awt.Font("Noto Sans", 0, 27)); // NOI18N
        jList2.setModel(new DefaultListModel<Trajeto>());
        jScrollPane2.setViewportView(jList2);

        jTextField1.setText("                   Cidade de Origem                          Cidade de Destino                            Horários de Partida e Chegada          ");
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        VoltarButton.setText("Voltar");
        VoltarButton.addActionListener(this::VoltarButtonActionPerformed);

        EditarButton.setText("Editar");
        EditarButton.addActionListener(this::EditarButtonActionPerformed);

        CadastrarFuncionarioButton.setText("Cadastrar Trajeto");
        CadastrarFuncionarioButton.addActionListener(this::CadastrarFuncionarioButtonActionPerformed);

        ExcluirFuncionarioButton.setText("Excluir Funcionário");
        ExcluirFuncionarioButton.addActionListener(this::ExcluirFuncionarioButtonActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(140, 140, 140)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 940, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(EditarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(CadastrarFuncionarioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addComponent(ExcluirFuncionarioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)))
                .addContainerGap(172, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(TituloPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(425, 425, 425))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EditarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CadastrarFuncionarioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ExcluirFuncionarioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(231, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(384, 384, 384)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(731, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(677, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        //frameTelas.trocarTela("FuncionarioDialog");
        
//        this.funcionarioDialog.carregarFuncionarioSelecionado(this.getFuncionarioSelecionado());
//        this.funcionarioDialog.setVisible(true);
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void VoltarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VoltarButtonActionPerformed
        frameTelas.trocarTela("menuGerentePanel");
    }//GEN-LAST:event_VoltarButtonActionPerformed

    private void EditarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditarButtonActionPerformed
        Trajeto selecionado = jList2.getSelectedValue();
        
        if(selecionado == null){
            JOptionPane.showMessageDialog(
            this,
            "Nenhum funcionário foi selecionado.\nSelecione um funcionário na lista para editar.",
            "Aviso",
            JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        this.trajetoSelecionado = selecionado;
//        this.funcionarioDialog.carregarFuncionarioSelecionado(funcionarioSelecionado);
//        this.funcionarioDialog.setVisible(true);
        carregarFuncionarios();
    }//GEN-LAST:event_EditarButtonActionPerformed

    
    
    private void CadastrarFuncionarioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CadastrarFuncionarioButtonActionPerformed
//        this.verifycpfDialog.setVisible(true);
//        if(verifycpfDialog.verificator == 1){
//            cadastrarFuncionarioDialog.prepararParaFuncionarioExistente(verifycpfDialog.cpfVerificado);
//            this.cadastrarFuncionarioDialog.setVisible(true);
//        }
//        if(verifycpfDialog.verificator == 2){
//            cadastrarFuncionarioDialog.mode = false;
//            cadastrarFuncionarioDialog.prepararParaNovoFuncionario();
//            this.cadastrarFuncionarioDialog.setVisible(true);
//        }
//        carregarFuncionarios();
    }//GEN-LAST:event_CadastrarFuncionarioButtonActionPerformed

    private void ExcluirFuncionarioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExcluirFuncionarioButtonActionPerformed
        Trajeto selecionado = jList2.getSelectedValue();
        
        if(selecionado == null){
            JOptionPane.showMessageDialog(
            this,
            "Nenhum trajeto foi selecionado para remoção.",
            "Aviso",
            JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        int resposta = JOptionPane.showConfirmDialog(
            this, 
            "Tem certeza que deseja excluir este trajeto ?", 
            "Confirmar Exclusão", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return; 
        }
        
//        boolean remocao = control.removerFuncionario(selecionado.getCpf());
//        if (remocao) {
//            JOptionPane.showMessageDialog(
//                this, 
//                "Trajeto excluído(a) com sucesso!", 
//                "Sucesso", 
//                JOptionPane.INFORMATION_MESSAGE
//            );
//        } else {
//            JOptionPane.showMessageDialog(
//                this, 
//                "Erro ao excluir o trajeto. Verifique se ele possui vínculos no sistema.", 
//                "Erro", 
//                JOptionPane.ERROR_MESSAGE
//            );
//        }
//        carregarFuncionarios();
    }//GEN-LAST:event_ExcluirFuncionarioButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CadastrarFuncionarioButton;
    private javax.swing.JButton EditarButton;
    private javax.swing.JButton ExcluirFuncionarioButton;
    private javax.swing.JPanel TituloPanel;
    private javax.swing.JLabel TituloTextPanel;
    private javax.swing.JButton VoltarButton;
    private javax.swing.JList<Trajeto> jList2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}


