/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import javax.swing.JOptionPane;
import model.Funcionario;
import model.Pessoa;

public class CadastrarFuncDialog extends javax.swing.JDialog {
    
    private FrameTelas frameTelas;
    private Funcionario funcionarioEmEdicao;
    public boolean mode, editando;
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
        this.editando = (f != null);
        this.mode = false;

        if (f == null) {
            jTextFieldCPF.setText("");
            jTextFieldNome.setText("");
            jTextFieldDataNasc.setText("");
            jTextFieldSexo.setText("");
            jTextFieldEmail.setText("");
            jTextFieldSenha.setText("");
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
    
    public void prepararParaFuncionarioExistente(String cpf) {
        this.editando = false;
        this.mode = true;

        control.FuncionarioControl control = new control.FuncionarioControl();
        Pessoa p = control.func_as_pessoa(cpf);

        jTextFieldCPF.setText(p.getCpf());
        jTextFieldNome.setText(p.getNome());
        jTextFieldSexo.setText(p.getSexo());
        jTextFieldEmail.setText(p.getEmail());
        jTextFieldSenha.setText(p.getSenha());

        if (p.getDataNascimento() != null) {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            jTextFieldDataNasc.setText(sdf.format(p.getDataNascimento()));
        } else {
            jTextFieldDataNasc.setText("");
        }

        jTextFieldCargo.setText("");
        jTextFieldSalario.setText("");

        setCamposPessoaEditaveis(false);
    }
    
    public void prepararParaNovoFuncionario() {
        this.editando = false;
        this.mode = false;

        carregarFuncionarioSelecionado(null); 
        this.editando = false;                
        this.mode = false;

        setCamposPessoaEditaveis(true);
    }


    private void setCamposPessoaEditaveis(boolean editavel) {
        jTextFieldNome.setEditable(editavel);
        jTextFieldCPF.setEditable(editavel);
        jTextFieldDataNasc.setEditable(editavel);
        jTextFieldSexo.setEditable(editavel);
        jTextFieldEmail.setEditable(editavel);
        jTextFieldSenha.setEditable(editavel);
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
        CancelarButton = new javax.swing.JButton();
        SalvarButton = new javax.swing.JButton();
        SalarioButton = new javax.swing.JButton();
        jButtonSenha = new javax.swing.JButton();
        jTextFieldNome = new javax.swing.JTextField();
        jTextFieldCPF = new javax.swing.JTextField();
        jTextFieldDataNasc = new javax.swing.JTextField();
        jTextFieldSexo = new javax.swing.JTextField();
        jTextFieldEmail = new javax.swing.JTextField();
        jTextFieldSenha = new javax.swing.JTextField();
        jTextFieldCargo = new javax.swing.JTextField();
        jTextFieldSalario = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Titulo.setFont(new java.awt.Font("Noto Sans", 0, 24)); // NOI18N
        Titulo.setText("Cadastrar Funcionário");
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

        jButtonSenha.setText("Senha:");
        jButtonSenha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSenhaActionPerformed(evt);
            }
        });

        jTextFieldSalario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldSalarioActionPerformed(evt);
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
                        .addContainerGap(173, Short.MAX_VALUE))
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
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldNome)
                            .addComponent(jTextFieldCPF)
                            .addComponent(jTextFieldDataNasc)
                            .addComponent(jTextFieldSexo)
                            .addComponent(jTextFieldEmail)
                            .addComponent(jTextFieldSenha)
                            .addComponent(jTextFieldCargo)
                            .addComponent(jTextFieldSalario, javax.swing.GroupLayout.DEFAULT_SIZE, 470, Short.MAX_VALUE))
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
                    .addComponent(jTextFieldNome))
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
                    .addComponent(jTextFieldSenha)
                    .addComponent(jButtonSenha, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldCargo)
                    .addComponent(jButtonCargo, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(SalarioButton, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jTextFieldSalario))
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
        control.FuncionarioControl control = new control.FuncionarioControl();
        String cargo = jTextFieldCargo.getText().trim();
        if (cargo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o cargo.");
            jTextFieldCargo.requestFocus();
            return;
        }
        float salario;
        try {
            String s = jTextFieldSalario.getText().trim().replace(",", ".");
            if (s.isEmpty()) throw new NumberFormatException();
            salario = Float.parseFloat(s);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Salário inválido!");
            jTextFieldSalario.requestFocus();
            return;
        }
        
        String gerenteCpf = frameTelas.usuario.getCpf();
        
        boolean sucesso;
        
        if (editando) {
            Funcionario f = new Funcionario();
            f.setCpf(this.funcionarioEmEdicao.getCpf());
            f.setNome(jTextFieldNome.getText().trim());
            f.setEmail(jTextFieldEmail.getText().trim());
            f.setSexo(jTextFieldSexo.getText().trim());
            f.setCargo(cargo);
            f.setSalario(salario);
        
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/mm/yyyy");
            sdf.setLenient(false);
            f.setDataNascimento(sdf.parse(jTextFieldDataNasc.getText().trim()));
        } catch (java.text.ParseException ex) {
            JOptionPane.showMessageDialog(this, "Data inválida! Use dd/mm/yyyy.");
            jTextFieldDataNasc.requestFocus();
            return;
        }
        sucesso = control.atualizar(f);
        
        } else if (mode) {
            String cpf = jTextFieldCPF.getText().trim();
            sucesso = control.adicionarFuncionario_JáCliente(cpf, cargo, salario, gerenteCpf);
        } else {
            Pessoa p = new Pessoa();
            p.setNome(jTextFieldNome.getText().trim());
            p.setCpf(jTextFieldCPF.getText().trim());
            p.setSexo(jTextFieldSexo.getText().trim());
            p.setEmail(jTextFieldEmail.getText().trim());
            p.setSenha(jTextFieldSenha.getText().trim());

            if(p.getNome().isEmpty()){
                JOptionPane.showMessageDialog(this, "Preencha o nome.");
                return;
            }
            if(p.getCpf().isEmpty()){
                JOptionPane.showMessageDialog(this, "Preencha o CPF.");
                return;
            }
            if(p.getEmail().isEmpty()){
                JOptionPane.showMessageDialog(this, "Preencha o Email.");
                return;
            }
            try {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                sdf.setLenient(false);
                p.setDataNascimento(sdf.parse(jTextFieldDataNasc.getText().trim()));
            } catch (java.text.ParseException ex) {
                JOptionPane.showMessageDialog(this, "Data inválida! Use dd/MM/yyyy.");
                jTextFieldDataNasc.requestFocus();
                return;
            }
            sucesso = control.adicionarFuncionario_NovaPessoa(p, cargo, salario, gerenteCpf);
        }
        if (sucesso) {
            JOptionPane.showMessageDialog(this, "Funcionário cadastrado com sucesso!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar/atualizar funcionário.");
        }
    }//GEN-LAST:event_SalvarButtonActionPerformed

    private void jButtonSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSenhaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonSenhaActionPerformed

    private void jTextFieldSalarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldSalarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldSalarioActionPerformed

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

        javax.swing.JTextField[] campos = {
            jTextFieldNome, jTextFieldCPF, jTextFieldDataNasc, jTextFieldSexo, jTextFieldEmail, jTextFieldSenha,jTextFieldCargo, jTextFieldSalario
        };
        for (javax.swing.JTextField campo : campos) {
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
        
        jTextFieldNome.putClientProperty("JTextField.placeholderText", "Digite o Nome");
        jTextFieldCPF.putClientProperty("JTextField.placeholderText", "Digite o CPF");
        jTextFieldDataNasc.putClientProperty("JTextField.placeholderText", "Digite a Data de Nascimento no formato (dd/mm/yyyy)");
        jTextFieldSexo.putClientProperty("JTextField.placeholderText", "Digite o Sexo");
        jTextFieldEmail.putClientProperty("JTextField.placeholderText", "Digite o Email");
        jTextFieldSenha.putClientProperty("JTextField.placeholderText", "Digite o Senha");
        jTextFieldCargo.putClientProperty("JTextField.placeholderText", "Digite o Cargo");
        jTextFieldSalario.putClientProperty("JTextField.placeholderText", "Digite o Salario");
        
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
    private javax.swing.JTextField jTextFieldCPF;
    private javax.swing.JTextField jTextFieldCargo;
    private javax.swing.JTextField jTextFieldDataNasc;
    private javax.swing.JTextField jTextFieldEmail;
    private javax.swing.JTextField jTextFieldNome;
    private javax.swing.JTextField jTextFieldSalario;
    private javax.swing.JTextField jTextFieldSenha;
    private javax.swing.JTextField jTextFieldSexo;
    // End of variables declaration//GEN-END:variables
}
