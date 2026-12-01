/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import javax.swing.JOptionPane;
import model.Funcionario;

public class VerificarCPFDialog extends javax.swing.JDialog {
    
    private FrameTelas frameTelas;
    private Funcionario funcionarioEmEdicao;
    private CadastrarFuncDialog cadastrarFuncionarioDialog;
    public int verificator;
    public String cpfVerificado;
    /**
     * Creates new form FuncionarioDialog
     */
    public VerificarCPFDialog(java.awt.Frame patern, boolean modal) {
        super(patern, modal);
        this.frameTelas = (FrameTelas)patern;
        initComponents();
        this.verificator = 0; 
        getContentPane().setBackground(new java.awt.Color(255, 255, 255)); 
        estilizarComponentes();

        setLocationRelativeTo(frameTelas);
    }

    public void carregarFuncionarioSelecionado(Funcionario f) {
        this.funcionarioEmEdicao = f;

        if (f == null) {
            jTextFieldCPF.setText("");
            return;
        }

        jTextFieldCPF.setText(f.getCpf());
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        Titulo = new javax.swing.JButton();
        jButtonCPF = new javax.swing.JButton();
        VoltarButton = new javax.swing.JButton();
        ConfirmarButton = new javax.swing.JButton();
        jTextFieldCPF = new javax.swing.JTextField();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Titulo.setFont(new java.awt.Font("Noto Sans", 0, 24)); // NOI18N
        Titulo.setText("Verificação de CPF");
        Titulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TituloActionPerformed(evt);
            }
        });

        jButtonCPF.setText("CPF:");
        jButtonCPF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCPFActionPerformed(evt);
            }
        });

        VoltarButton.setText("Voltar");
        VoltarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VoltarButtonActionPerformed(evt);
            }
        });

        ConfirmarButton.setText("Confirmar");
        ConfirmarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfirmarButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonCPF, javax.swing.GroupLayout.DEFAULT_SIZE, 81, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jTextFieldCPF, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ConfirmarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(Titulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(Titulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButtonCPF, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jTextFieldCPF))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ConfirmarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TituloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TituloActionPerformed

    private void jButtonCPFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCPFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonCPFActionPerformed

    private void VoltarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VoltarButtonActionPerformed
        this.verificator = 0;
        dispose();
    }//GEN-LAST:event_VoltarButtonActionPerformed

    private void ConfirmarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmarButtonActionPerformed
        String cpf = jTextFieldCPF.getText().trim(); 
        
        if (cpf.isEmpty() || cpf.length() != 11) {
            JOptionPane.showMessageDialog(this,
                "Informe um CPF válido.", "Aviso", JOptionPane.WARNING_MESSAGE);
            jTextFieldCPF.requestFocus();
            return;
        }
        
        control.FuncionarioControl control = new control.FuncionarioControl();
        if (control.existeFuncionario(cpf)) {
            JOptionPane.showMessageDialog(this,
                "Já existe um funcionário cadastrado com o CPF " + cpf + ".\n" +
                "Informe outro CPF.",
                "CPF já cadastrado",
                JOptionPane.ERROR_MESSAGE);
            jTextFieldCPF.requestFocus();
            return;
        }
        this.cpfVerificado = cpf;
        
        boolean ExisteFuncionario = control.existenciaFuncionario(cpf);
        if(ExisteFuncionario)this.verificator = 1;
        else this.verificator = 2;
        dispose();
    }//GEN-LAST:event_ConfirmarButtonActionPerformed

    private void estilizarComponentes() {
        
        java.awt.Font fonteLabel = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13);
        java.awt.Color corLabel = new java.awt.Color(51, 65, 85);
        java.awt.Color corFundoLabel = new java.awt.Color(248, 250, 252);

        javax.swing.JButton[] botoesLabel = {
            jButtonCPF
        };
        
        for (javax.swing.JButton btn : botoesLabel) {
            btn.setFont(fonteLabel);
            btn.setForeground(corLabel);
            btn.setBackground(corFundoLabel);
            btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        }

        javax.swing.JTextField[] campos = {
            jTextFieldCPF
        };
        for (javax.swing.JTextField campo : campos) {
            campo.setBackground(new java.awt.Color(248, 250, 252));
            campo.setForeground(new java.awt.Color(15, 23, 42));
            campo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
            campo.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)); // Margem interna
            campo.putClientProperty("FlatLaf.style",
                "background: #F8FAFC; borderColor: #CBD5E1; focusedBorderColor: #0284C7; " +
                "borderWidth: 1; focusWidth: 2; margin: 8,12,8,12");
        }

        VoltarButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        VoltarButton.setFocusPainted(false);
        VoltarButton.putClientProperty("FlatLaf.style",
            "arc: 12; background: #0284C7; foreground: #FFFFFF; borderWidth: 0; " +
            "hoverBackground: #0369A1; pressedBackground: #075985; font: bold 14");

        ConfirmarButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ConfirmarButton.setFocusPainted(false);
        ConfirmarButton.putClientProperty("FlatLaf.style",
            "arc: 12; background: #16A34A; foreground: #FFFFFF; borderWidth: 0; " +
            "hoverBackground: #15803D; pressedBackground: #166534; font: bold 14");

        Titulo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        Titulo.setForeground(new java.awt.Color(15, 23, 42));
        Titulo.setContentAreaFilled(false);
        Titulo.setBorderPainted(false);
        Titulo.setFocusPainted(false);
        
        jTextFieldCPF.putClientProperty("JTextField.placeholderText", "Digite o CPF");
        
    }
    public static void main(String args[]) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VerificarCPFDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VerificarCPFDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VerificarCPFDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VerificarCPFDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                VerificarCPFDialog dialog = new VerificarCPFDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ConfirmarButton;
    private javax.swing.JButton Titulo;
    private javax.swing.JButton VoltarButton;
    private javax.swing.JButton jButtonCPF;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextFieldCPF;
    // End of variables declaration//GEN-END:variables
}
