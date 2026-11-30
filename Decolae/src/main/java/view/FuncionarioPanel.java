/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import DAO.FuncionarioDAO;
import control.FuncionarioControl;
import java.awt.Color;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

import model.Funcionario;

public class FuncionarioPanel extends javax.swing.JPanel {
    
    private FrameTelas frameTelas;
    private FuncionarioControl control;
//    private List<Funcionario> listaFuncionarios;
    private Funcionario funcionarioSelecionado;
    private FuncionarioDialog funcionarioDialog;
    private VerificarCPFDialog verifycpfDialog;
    private CadastrarFuncDialog cadastrarFuncionarioDialog;
    
    public FuncionarioPanel(FrameTelas frameTelas){
        this.frameTelas = frameTelas;
        initComponents();
        inicializarVariaveis();
        this.control = new FuncionarioControl(); 
        estilizarComponentes();
        
        carregarFuncionarios();
    }
    
    public void inicializarVariaveis(){
        this.funcionarioDialog = new FuncionarioDialog(this.frameTelas, true);
        this.verifycpfDialog = new VerificarCPFDialog(this.frameTelas, true);
        this.cadastrarFuncionarioDialog = new CadastrarFuncDialog(this.frameTelas, true);
    }
    
    public FuncionarioPanel() {
        initComponents();
        carregarFuncionarios();
    }
    
    public Funcionario getFuncionarioSelecionado() {
        return this.funcionarioSelecionado;
    }
    
    public void carregarFuncionarios(){
        FuncionarioDAO dao = new FuncionarioDAO();
        ArrayList<Funcionario> funcionarios = dao.listarFuncionarios();
        DefaultListModel<Funcionario> model = new DefaultListModel<>();
        for (Funcionario f : funcionarios) {
            model.addElement(f);
        }

        jList2.setModel(model);
    }
    
    private void estilizarComponentes() {
        
        this.setBackground(new Color(11, 17, 32)); 
        this.jPanel1.setBackground(new Color(255, 255, 255)); 
        this.jPanel2.setBackground(new Color(255, 255, 255)); 

        this.jPanel1.putClientProperty("FlatLaf.style", "arc: 32; border: 1,1,1,1, #334155, 1, 32");

        this.jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 32));
        this.jLabel1.setForeground(new Color(15, 23, 42));

        this.jTextField1.setEditable(false);
        this.jTextField1.setBackground(new Color(248, 250, 252));
        this.jTextField1.setForeground(new Color(100, 116, 139));
        this.jTextField1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        this.jTextField1.putClientProperty("FlatLaf.style", "arc: 8; borderColor: #CBD5E1; borderWidth: 1;");

        this.jList2.setBackground(new Color(248, 250, 252));
        this.jList2.setForeground(new Color(15, 23, 42));
        this.jList2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
        this.jList2.setSelectionBackground(new Color(8, 126, 189));
        this.jList2.setSelectionForeground(Color.WHITE);
        this.jList2.setFixedCellHeight(40); 

        this.jScrollPane2.putClientProperty("FlatLaf.style", "arc: 12; borderColor: #CBD5E1; borderWidth: 1;");
        this.jScrollPane2.setBorder(javax.swing.BorderFactory.createEmptyBorder());

        this.VoltarButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        this.VoltarButton.setFocusPainted(false);
        this.VoltarButton.putClientProperty("FlatLaf.style",
            "arc: 12; background: #0284C7; foreground: #FFFFFF; borderWidth: 0; " +
            "hoverBackground: #0369A1; pressedBackground: #075985; font: bold 14");

        this.EditarButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        this.EditarButton.setFocusPainted(false);
        this.EditarButton.putClientProperty("FlatLaf.style",
            "arc: 12; background: #16A34A; foreground: #FFFFFF; borderWidth: 0; " +
            "hoverBackground: #15803D; pressedBackground: #166534; font: bold 14");

        // 7. Estilizando o Botão "Cadastrar Novo Funcionário" (Laranja/Destaque)
        this.CadastrarFuncionarioButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        this.CadastrarFuncionarioButton.setFocusPainted(false);
        this.CadastrarFuncionarioButton.putClientProperty("FlatLaf.style",
            "arc: 12; background: #EA580C; foreground: #FFFFFF; borderWidth: 0; " +
            "hoverBackground: #C2410C; pressedBackground: #9A3412; font: bold 14");
        
        this.ExcluirFuncionarioButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        this.ExcluirFuncionarioButton.setFocusPainted(false);
        this.ExcluirFuncionarioButton.putClientProperty("FlatLaf.style",
    "arc: 12; background: #b91c1c; foreground: #FFFFFF; borderWidth: 0; " + 
    "hoverBackground: #dc2626; pressedBackground: #991b1b; font: bold 14");
        
                
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();
        jTextField1 = new javax.swing.JTextField();
        VoltarButton = new javax.swing.JButton();
        EditarButton = new javax.swing.JButton();
        CadastrarFuncionarioButton = new javax.swing.JButton();
        ExcluirFuncionarioButton = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Noto Sans", 0, 40)); // NOI18N
        jLabel1.setText("Funcionários");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(70, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jList2.setFont(new java.awt.Font("Noto Sans", 0, 27)); // NOI18N
        jList2.setModel(new DefaultListModel<Funcionario>());
        jScrollPane2.setViewportView(jList2);

        jTextField1.setText("                    CPF do Funcionário                    |                              Nome                              |                        Cargo                         |                                        Salário ");
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        VoltarButton.setText("Voltar");
        VoltarButton.addActionListener(this::VoltarButtonActionPerformed);

        EditarButton.setText("Editar");
        EditarButton.addActionListener(this::EditarButtonActionPerformed);

        CadastrarFuncionarioButton.setText("Cadastrar Novo Funcionário");
        CadastrarFuncionarioButton.addActionListener(this::CadastrarFuncionarioButtonActionPerformed);

        ExcluirFuncionarioButton.setText("Excluir Funcionário");
        ExcluirFuncionarioButton.addActionListener(this::ExcluirFuncionarioButtonActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(387, 387, 387)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                                .addGap(49, 49, 49)))))
                .addContainerGap(172, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        
        this.funcionarioDialog.carregarFuncionarioSelecionado(this.getFuncionarioSelecionado());
        this.funcionarioDialog.setVisible(true);
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void VoltarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VoltarButtonActionPerformed
        frameTelas.trocarTela("menuGerentePanel");
    }//GEN-LAST:event_VoltarButtonActionPerformed

    private void EditarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditarButtonActionPerformed
        Funcionario selecionado = jList2.getSelectedValue();
        
        if(selecionado == null){
            JOptionPane.showMessageDialog(
            this,
            "Nenhum funcionário foi selecionado.\nSelecione um funcionário na lista para editar.",
            "Aviso",
            JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        this.funcionarioSelecionado = selecionado;
        this.funcionarioDialog.carregarFuncionarioSelecionado(funcionarioSelecionado);
        this.funcionarioDialog.setVisible(true);
        carregarFuncionarios();
    }//GEN-LAST:event_EditarButtonActionPerformed

    
    
    private void CadastrarFuncionarioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CadastrarFuncionarioButtonActionPerformed
        this.verifycpfDialog.setVisible(true);
        if(verifycpfDialog.verificator == 1){
            cadastrarFuncionarioDialog.prepararParaFuncionarioExistente(verifycpfDialog.cpfVerificado);
            this.cadastrarFuncionarioDialog.setVisible(true);
        }
        if(verifycpfDialog.verificator == 2){
            cadastrarFuncionarioDialog.mode = false;
            cadastrarFuncionarioDialog.prepararParaNovoFuncionario();
            this.cadastrarFuncionarioDialog.setVisible(true);
        }
        carregarFuncionarios();
    }//GEN-LAST:event_CadastrarFuncionarioButtonActionPerformed

    private void ExcluirFuncionarioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExcluirFuncionarioButtonActionPerformed
        Funcionario selecionado = jList2.getSelectedValue();
        
        if(selecionado == null){
            JOptionPane.showMessageDialog(
            this,
            "Nenhum funcionário foi selecionado para remoção.",
            "Aviso",
            JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        int resposta = JOptionPane.showConfirmDialog(
            this, 
            "Tem certeza que deseja excluir o funcionário(a):\n" + selecionado.getNome() + "?", 
            "Confirmar Exclusão", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return; 
        }
        
        boolean remocao = control.removerFuncionario(selecionado.getCpf());
        if (remocao) {
            JOptionPane.showMessageDialog(
                this, 
                "Funcionário(a) excluído(a) com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this, 
                "Erro ao excluir o funcionário(a). Verifique se ele possui vínculos no sistema.", 
                "Erro", 
                JOptionPane.ERROR_MESSAGE
            );
        }
        carregarFuncionarios();
    }//GEN-LAST:event_ExcluirFuncionarioButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CadastrarFuncionarioButton;
    private javax.swing.JButton EditarButton;
    private javax.swing.JButton ExcluirFuncionarioButton;
    private javax.swing.JButton VoltarButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JList<Funcionario> jList2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}


