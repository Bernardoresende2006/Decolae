/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import javax.swing.JOptionPane;
import model.Funcionario;

public class CadastrarFuncDialog extends javax.swing.JDialog {
    
    private FrameTelas frameTelas;
    private Funcionario funcionarioEmEdicao;
    /**
     * Creates new form FuncionarioDialog
     */
    public CadastrarFuncDialog(java.awt.Frame patern, boolean modal) {
        super(patern, modal);
        this.frameTelas = (FrameTelas)patern;
        initComponents();
        getContentPane().setBackground(new java.awt.Color(255, 255, 255)); 
        estilizarComponentes();
        
        setLocationRelativeTo(frameTelas);
    }

    public void carregarFuncionarioSelecionado(Funcionario f) {
        this.funcionarioEmEdicao = f;

        if (f == null) {
            jTextAreaCPF.setText("");
            jTextAreaNome.setText("");
            jTextAreaDataNasc.setText("");
            jTextAreaSexo.setText("");
            jTextAreaEmail.setText("");
            jTextAreaSenha.setText("");
            jTextAreaCargo.setText("");
            jTextAreaSalario.setText(""); 
            return;
        }

        jTextAreaCPF.setText(f.getCpf());
        jTextAreaNome.setText(f.getNome());

        if (f.getDataNascimento() != null) {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            jTextAreaDataNasc.setText(sdf.format(f.getDataNascimento()));
        } else {
            jTextAreaDataNasc.setText("");
        }

        jTextAreaSexo.setText(f.getSexo());
        jTextAreaEmail.setText(f.getEmail());
        jTextAreaCargo.setText(f.getCargo());
        jTextAreaSalario.setText(String.valueOf(f.getSalario())); 
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Titulo = new javax.swing.JButton();
        jScrollPane12 = new javax.swing.JScrollPane();
        jTextAreaDataNasc = new javax.swing.JTextArea();
        jScrollPane11 = new javax.swing.JScrollPane();
        jTextAreaSalario = new javax.swing.JTextArea();
        jScrollPane10 = new javax.swing.JScrollPane();
        jTextAreaSexo = new javax.swing.JTextArea();
        jScrollPane9 = new javax.swing.JScrollPane();
        jTextAreaEmail = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaNome = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaCPF = new javax.swing.JTextArea();
        jButtonCargo = new javax.swing.JButton();
        jButtonEmail = new javax.swing.JButton();
        jButtonCPF = new javax.swing.JButton();
        jButtonSexo = new javax.swing.JButton();
        data_nascButton = new javax.swing.JButton();
        NomeButton = new javax.swing.JButton();
        CancelarButton = new javax.swing.JButton();
        SalvarButton = new javax.swing.JButton();
        SalarioButton = new javax.swing.JButton();
        jScrollPane13 = new javax.swing.JScrollPane();
        jTextAreaCargo = new javax.swing.JTextArea();
        jScrollPane14 = new javax.swing.JScrollPane();
        jTextAreaSenha = new javax.swing.JTextArea();
        jButtonSenha = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Titulo.setFont(new java.awt.Font("Noto Sans", 0, 24)); // NOI18N
        Titulo.setText("Cadastrar Funcionário");
        Titulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TituloActionPerformed(evt);
            }
        });

        jTextAreaDataNasc.setColumns(20);
        jTextAreaDataNasc.setRows(5);
        jScrollPane12.setViewportView(jTextAreaDataNasc);

        jTextAreaSalario.setColumns(20);
        jTextAreaSalario.setRows(5);
        jScrollPane11.setViewportView(jTextAreaSalario);

        jTextAreaSexo.setColumns(20);
        jTextAreaSexo.setRows(5);
        jScrollPane10.setViewportView(jTextAreaSexo);

        jTextAreaEmail.setColumns(20);
        jTextAreaEmail.setRows(5);
        jScrollPane9.setViewportView(jTextAreaEmail);

        jTextAreaNome.setColumns(20);
        jTextAreaNome.setRows(5);
        jScrollPane2.setViewportView(jTextAreaNome);

        jTextAreaCPF.setColumns(20);
        jTextAreaCPF.setRows(5);
        jScrollPane1.setViewportView(jTextAreaCPF);

        jButtonCargo.setText("Cargo");
        jButtonCargo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCargoActionPerformed(evt);
            }
        });

        jButtonEmail.setText("Email:");
        jButtonEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEmailActionPerformed(evt);
            }
        });

        jButtonCPF.setText("CPF:");
        jButtonCPF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCPFActionPerformed(evt);
            }
        });

        jButtonSexo.setText("Sexo:");

        data_nascButton.setText("Data Nascimento");

        NomeButton.setText("Nome:");
        NomeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NomeButtonActionPerformed(evt);
            }
        });

        CancelarButton.setText("Cancelar");
        CancelarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarButtonActionPerformed(evt);
            }
        });

        SalvarButton.setText("Salvar");
        SalvarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalvarButtonActionPerformed(evt);
            }
        });

        SalarioButton.setText("Salário");

        jTextAreaCargo.setColumns(20);
        jTextAreaCargo.setRows(5);
        jScrollPane13.setViewportView(jTextAreaCargo);

        jTextAreaSenha.setColumns(20);
        jTextAreaSenha.setRows(5);
        jScrollPane14.setViewportView(jTextAreaSenha);

        jButtonSenha.setText("Senha:");
        jButtonSenha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSenhaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(CancelarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(SalvarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButtonCargo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonEmail, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonSexo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(NomeButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonCPF, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(data_nascButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(SalarioButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonSenha, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 470, Short.MAX_VALUE)
                                    .addComponent(jScrollPane2)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jScrollPane10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 470, Short.MAX_VALUE)
                                        .addComponent(jScrollPane13, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane9, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane14, javax.swing.GroupLayout.Alignment.LEADING))
                                    .addComponent(jScrollPane11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(16, 16, 16))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Titulo)
                .addGap(189, 189, 189))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(Titulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(NomeButton, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonCPF, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(data_nascButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane13, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonCargo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(SalarioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SalvarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CancelarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TituloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TituloActionPerformed

    private void jButtonCargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCargoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonCargoActionPerformed

    private void jButtonEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonEmailActionPerformed

    private void jButtonCPFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCPFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonCPFActionPerformed

    private void NomeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NomeButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NomeButtonActionPerformed

    private void CancelarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarButtonActionPerformed
        JOptionPane.showMessageDialog(this,"Ação Cancelada.","Aviso",JOptionPane.WARNING_MESSAGE);        
        dispose();
    }//GEN-LAST:event_CancelarButtonActionPerformed

    private void SalvarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalvarButtonActionPerformed
        Funcionario f = new Funcionario();
        f.setCpf(this.funcionarioEmEdicao.getCpf()); 
        f.setNome(jTextAreaNome.getText().trim());
        f.setEmail(jTextAreaEmail.getText().trim());
        f.setSexo(jTextAreaSexo.getText().trim());
        f.setCargo(jTextAreaCargo.getText().trim());

        // Conversão da Data
        try {
            String dataStr = jTextAreaDataNasc.getText().trim();
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false); 

            // O parse() retorna um java.util.Date e nós setamos no modelo
            f.setDataNascimento(sdf.parse(dataStr)); 

        } catch (java.text.ParseException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Data inválida! O formato correto é dd/MM/yyyy.");
            jTextAreaDataNasc.requestFocus();
            return; 
        }

        // Conversão do Salário
        try {
            String salarioStr = jTextAreaSalario.getText().trim().replace(",", ".");
            if (salarioStr.isEmpty()) throw new NumberFormatException();
            f.setSalario(Float.parseFloat(salarioStr));
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Salário inválido!");
            jTextAreaSalario.requestFocus();
            return; 
        }

        // Chama a control
        control.FuncionarioControl control = new control.FuncionarioControl();
        boolean sucesso = control.atualizar(f);

        if (sucesso) {
            javax.swing.JOptionPane.showMessageDialog(this, "Sucesso!");
            dispose();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao atualizar.");
        }
    }//GEN-LAST:event_SalvarButtonActionPerformed

    private void jButtonSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSenhaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonSenhaActionPerformed

    private void estilizarComponentes() {
        
        java.awt.Font fonteLabel = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13);
        java.awt.Color corLabel = new java.awt.Color(51, 65, 85);
        java.awt.Color corFundoLabel = new java.awt.Color(248, 250, 252);

        javax.swing.JButton[] botoesLabel = {
            NomeButton, jButtonCPF, data_nascButton, jButtonSexo, jButtonEmail, jButtonSenha,jButtonCargo, SalarioButton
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

        javax.swing.JTextArea[] campos = {
            jTextAreaNome, jTextAreaCPF, jTextAreaDataNasc, jTextAreaSexo, jTextAreaEmail, jTextAreaSenha,jTextAreaCargo, jTextAreaSalario
        };
        for (javax.swing.JTextArea campo : campos) {
            campo.setBackground(new java.awt.Color(248, 250, 252));
            campo.setForeground(new java.awt.Color(15, 23, 42));
            campo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
            campo.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)); // Margem interna
            campo.putClientProperty("FlatLaf.style",
                "arc: 12; borderColor: #CBD5E1; focusedBorderColor: #0284C7; borderWidth: 1; focusWidth: 2; margin: 0,12,0,12");
        }

        CancelarButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CancelarButton.setFocusPainted(false);
        CancelarButton.putClientProperty("FlatLaf.style",
            "arc: 12; background: #0284C7; foreground: #FFFFFF; borderWidth: 0; " +
            "hoverBackground: #0369A1; pressedBackground: #075985; font: bold 14");

        SalvarButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SalvarButton.setFocusPainted(false);
        SalvarButton.putClientProperty("FlatLaf.style",
            "arc: 12; background: #16A34A; foreground: #FFFFFF; borderWidth: 0; " +
            "hoverBackground: #15803D; pressedBackground: #166534; font: bold 14");

        Titulo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        Titulo.setForeground(new java.awt.Color(15, 23, 42));
        Titulo.setContentAreaFilled(false);
        Titulo.setBorderPainted(false);
        Titulo.setFocusPainted(false);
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
            java.util.logging.Logger.getLogger(CadastrarFuncDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CadastrarFuncDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CadastrarFuncDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CadastrarFuncDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                CadastrarFuncDialog dialog = new CadastrarFuncDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton CancelarButton;
    private javax.swing.JButton NomeButton;
    private javax.swing.JButton SalarioButton;
    private javax.swing.JButton SalvarButton;
    private javax.swing.JButton Titulo;
    private javax.swing.JButton data_nascButton;
    private javax.swing.JButton jButtonCPF;
    private javax.swing.JButton jButtonCargo;
    private javax.swing.JButton jButtonEmail;
    private javax.swing.JButton jButtonSenha;
    private javax.swing.JButton jButtonSexo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTextArea jTextAreaCPF;
    private javax.swing.JTextArea jTextAreaCargo;
    private javax.swing.JTextArea jTextAreaDataNasc;
    private javax.swing.JTextArea jTextAreaEmail;
    private javax.swing.JTextArea jTextAreaNome;
    private javax.swing.JTextArea jTextAreaSalario;
    private javax.swing.JTextArea jTextAreaSenha;
    private javax.swing.JTextArea jTextAreaSexo;
    // End of variables declaration//GEN-END:variables
}
