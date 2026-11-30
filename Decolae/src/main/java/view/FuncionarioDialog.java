/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import model.Funcionario;

public class FuncionarioDialog extends javax.swing.JDialog {
    
    private FrameTelas frameTelas;
    private Funcionario funcionarioEmEdicao;
    
    /**
     * Creates new form FuncionarioDialog
     */
    public FuncionarioDialog(java.awt.Frame patern, boolean modal) {
        super(patern, modal);
        this.frameTelas = (FrameTelas)patern;
        initComponents();
        getContentPane().setBackground(new java.awt.Color(255, 255, 255)); 
        estilizarComponentes();
        
        jTextFieldCPF.setEditable(false);

        setLocationRelativeTo(frameTelas);
    }

    public void carregarFuncionarioSelecionado(Funcionario f) {
        this.funcionarioEmEdicao = f;

        if (f == null) {
            jTextFieldCPF.setText("");
            jTextFieldNome.setText("");
            jTextFieldDataNasc.setText("");
            jTextFieldSexo.setText("");
            jTextFieldEmail.setText("");
            jTextFieldCargo.setText("");
            jTextFieldSalario.setText(""); 
            return;
        }

        jTextFieldCPF.setText(f.getCpf());
        jTextFieldNome.setText(f.getNome());

        if (f.getDataNascimento() != null) {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            jTextFieldDataNasc.setText(sdf.format(f.getDataNascimento()));
        } else {
            jTextFieldDataNasc.setText("");
        }

        jTextFieldSexo.setText(f.getSexo());
        jTextFieldEmail.setText(f.getEmail());
        jTextFieldCargo.setText(f.getCargo());
        jTextFieldSalario.setText(String.valueOf(f.getSalario())); 
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Titulo = new javax.swing.JButton();
        jButtonCargo = new javax.swing.JButton();
        jButtonEmail = new javax.swing.JButton();
        jButtonCPF = new javax.swing.JButton();
        jButtonSexo = new javax.swing.JButton();
        data_nascButton = new javax.swing.JButton();
        NomeButton = new javax.swing.JButton();
        VoltarButton = new javax.swing.JButton();
        SalvarButton = new javax.swing.JButton();
        SalarioButton = new javax.swing.JButton();
        jTextFieldNome = new javax.swing.JTextField();
        jTextFieldCPF = new javax.swing.JTextField();
        jTextFieldDataNasc = new javax.swing.JTextField();
        jTextFieldSexo = new javax.swing.JTextField();
        jTextFieldEmail = new javax.swing.JTextField();
        jTextFieldCargo = new javax.swing.JTextField();
        jTextFieldSalario = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Titulo.setFont(new java.awt.Font("Noto Sans", 0, 24)); // NOI18N
        Titulo.setText("Editar Funcionário");
        Titulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TituloActionPerformed(evt);
            }
        });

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

        VoltarButton.setText("Voltar");
        VoltarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VoltarButtonActionPerformed(evt);
            }
        });

        SalvarButton.setText("Salvar");
        SalvarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalvarButtonActionPerformed(evt);
            }
        });

        SalarioButton.setText("Salário");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButtonCargo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonEmail, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonSexo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(NomeButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonCPF, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(data_nascButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(SalarioButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(SalvarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jTextFieldNome)
                            .addComponent(jTextFieldCPF)
                            .addComponent(jTextFieldDataNasc)
                            .addComponent(jTextFieldSexo)
                            .addComponent(jTextFieldEmail)
                            .addComponent(jTextFieldCargo)
                            .addComponent(jTextFieldSalario, javax.swing.GroupLayout.DEFAULT_SIZE, 456, Short.MAX_VALUE)))
                    .addComponent(Titulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldNome)
                    .addComponent(NomeButton, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldCPF)
                    .addComponent(jButtonCPF, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldDataNasc)
                    .addComponent(data_nascButton, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldSexo)
                    .addComponent(jButtonSexo, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldEmail)
                    .addComponent(jButtonEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButtonCargo, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jTextFieldCargo))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(SalarioButton, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jTextFieldSalario))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SalvarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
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

    private void VoltarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VoltarButtonActionPerformed
        dispose();
    }//GEN-LAST:event_VoltarButtonActionPerformed

    private void SalvarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalvarButtonActionPerformed
        Funcionario f = new Funcionario();
        f.setCpf(this.funcionarioEmEdicao.getCpf()); 
        f.setNome(jTextFieldNome.getText().trim());
        f.setEmail(jTextFieldEmail.getText().trim());
        f.setSexo(jTextFieldSexo.getText().trim());
        f.setCargo(jTextFieldCargo.getText().trim());

        // Conversão da Data
        try {
            String dataStr = jTextFieldDataNasc.getText().trim();
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false); 

            // O parse() retorna um java.util.Date e nós setamos no modelo
            f.setDataNascimento(sdf.parse(dataStr)); 

        } catch (java.text.ParseException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Data inválida! O formato correto é dd/MM/yyyy.");
            jTextFieldDataNasc.requestFocus();
            return; 
        }

        // Conversão do Salário
        try {
            String salarioStr = jTextFieldSalario.getText().trim().replace(",", ".");
            if (salarioStr.isEmpty()) throw new NumberFormatException();
            f.setSalario(Float.parseFloat(salarioStr));
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Salário inválido!");
            jTextFieldSalario.requestFocus();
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

    private void estilizarComponentes() {

    // === Paleta do FuncionarioPanel ===
    final java.awt.Color FUNDO        = new java.awt.Color(11, 18, 32);
    final java.awt.Color FUNDO_CARD   = new java.awt.Color(23, 34, 53);
    final java.awt.Color FUNDO_HEADER = new java.awt.Color(15, 23, 42);
    final java.awt.Color BRANCO       = java.awt.Color.WHITE;
    final java.awt.Color CINZA        = new java.awt.Color(148, 163, 184);

    // Fundo do dialog
    getContentPane().setBackground(FUNDO);

    // Título com destaque azul igual ao jLabel1 do panel
    Titulo.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 26));
    Titulo.setForeground(FUNDO);
    Titulo.setText("<html> <font color='#38BDF8'>Editar</font>"
                 + " <font color='#FFFFFF'>Funcionário</font></html>");
    Titulo.setContentAreaFilled(false);
    Titulo.setBorderPainted(false);
    Titulo.setFocusPainted(false);
    Titulo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

    // Labels (representados por JButtons no design do form)
    javax.swing.JButton[] botoesLabel = {
        NomeButton, jButtonCPF, data_nascButton,
        jButtonSexo, jButtonEmail, jButtonCargo, SalarioButton
    };
    for (javax.swing.JButton btn : botoesLabel) {
        btn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btn.setForeground(CINZA);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
    }

    // Campos de texto iguais ao jTextField1 do panel (header escuro + borda arredondada)
    javax.swing.JTextField[] campos = {
        jTextFieldNome, jTextFieldCPF, jTextFieldDataNasc,
        jTextFieldSexo, jTextFieldEmail, jTextFieldCargo, jTextFieldSalario
    };
    for (javax.swing.JTextField campo : campos) {
        campo.setBackground(FUNDO_HEADER);
        campo.setForeground(BRANCO);
        campo.setCaretColor(BRANCO);
        campo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        campo.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        campo.putClientProperty(
            "FlatLaf.style",
            "arc: 12; background: #0F172A; foreground: #FFFFFF; " +
            "borderColor: #334155; focusedBorderColor: #0284C7; " +
            "borderWidth: 1; focusWidth: 2; margin: 0,12,0,12"
        );
    }
    // CPF é somente leitura mas mantém aparência (apenas cinza)
    jTextFieldCPF.setDisabledTextColor(CINZA);

    // Botões no mesmo padrão do FuncionarioPanel
    estilizarBotao(VoltarButton, "#087EBD", "#1EA0DC", "#075985"); // azul
    estilizarBotao(SalvarButton, "#16A34A", "#22C55E", "#15803D"); // verde
}

private void estilizarBotao(javax.swing.JButton btn,
                            String bg, String hover, String pressed) {
    btn.setForeground(java.awt.Color.WHITE);
    btn.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 14));
    btn.setFocusPainted(false);
    btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn.putClientProperty(
        "FlatLaf.style",
        "arc: 12; background: " + bg + "; foreground: #FFFFFF; " +
        "hoverBackground: " + hover + "; pressedBackground: " + pressed +
        "; borderWidth: 0"
    );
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
            java.util.logging.Logger.getLogger(FuncionarioDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FuncionarioDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FuncionarioDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FuncionarioDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FuncionarioDialog dialog = new FuncionarioDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton NomeButton;
    private javax.swing.JButton SalarioButton;
    private javax.swing.JButton SalvarButton;
    private javax.swing.JButton Titulo;
    private javax.swing.JButton VoltarButton;
    private javax.swing.JButton data_nascButton;
    private javax.swing.JButton jButtonCPF;
    private javax.swing.JButton jButtonCargo;
    private javax.swing.JButton jButtonEmail;
    private javax.swing.JButton jButtonSexo;
    private javax.swing.JTextField jTextFieldCPF;
    private javax.swing.JTextField jTextFieldCargo;
    private javax.swing.JTextField jTextFieldDataNasc;
    private javax.swing.JTextField jTextFieldEmail;
    private javax.swing.JTextField jTextFieldNome;
    private javax.swing.JTextField jTextFieldSalario;
    private javax.swing.JTextField jTextFieldSexo;
    // End of variables declaration//GEN-END:variables
}
