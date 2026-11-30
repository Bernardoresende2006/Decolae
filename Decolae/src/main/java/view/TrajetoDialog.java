/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import model.Trajeto;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

public class TrajetoDialog extends javax.swing.JDialog {
    
    private FrameTelas frameTelas;
    private Trajeto trajetoEmEdicao;
    
    /**
     * Creates new form FuncionarioDialog
     */
    public TrajetoDialog(java.awt.Frame patern, boolean modal) {
        super(patern, modal);
        this.frameTelas = (FrameTelas)patern;
        initComponents();
        getContentPane().setBackground(new java.awt.Color(255, 255, 255)); 
        estilizarComponentes();
        
        jTextFieldCidadeDestino.setEditable(false);

        setLocationRelativeTo(frameTelas);
    }

    public void carregarTrajetoSelecionado(Trajeto f) {
        this.trajetoEmEdicao = f;
        DateTimeFormatter formatadorHora = DateTimeFormatter.ofPattern("HH:mm");

        if (f == null) {
            jTextFieldCidadeDestino.setText("");
            jTextFieldCidadeOrigem.setText("");
            jTextFieldHorarioPart.setText("");
            jTextFieldHorarioCheg.setText("");
            return;
        }

        jTextFieldCidadeDestino.setText(f.getDestino());
        jTextFieldCidadeOrigem.setText(f.getOrigem());
        jTextFieldHorarioPart.setText(f.getHoraPartida() != null ? f.getHoraPartida().format(formatadorHora) : "");
        jTextFieldHorarioCheg.setText(f.getHoraChegada() != null ? f.getHoraChegada().format(formatadorHora) : "");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Titulo = new javax.swing.JButton();
        jButtonCidadeDestino = new javax.swing.JButton();
        jButtonHorarioCheg = new javax.swing.JButton();
        HorarioPartButton = new javax.swing.JButton();
        CidadeOrigemButton = new javax.swing.JButton();
        VoltarButton = new javax.swing.JButton();
        SalvarButton = new javax.swing.JButton();
        jTextFieldCidadeOrigem = new javax.swing.JTextField();
        jTextFieldCidadeDestino = new javax.swing.JTextField();
        jTextFieldHorarioPart = new javax.swing.JTextField();
        jTextFieldHorarioCheg = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Titulo.setFont(new java.awt.Font("Noto Sans", 0, 24)); // NOI18N
        Titulo.setText("Editar Trajeto");
        Titulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TituloActionPerformed(evt);
            }
        });

        jButtonCidadeDestino.setText("Cidade de Destino");
        jButtonCidadeDestino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCidadeDestinoActionPerformed(evt);
            }
        });

        jButtonHorarioCheg.setText("Horário de Chegada");

        HorarioPartButton.setText("Horário de Partida");
        HorarioPartButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HorarioPartButtonActionPerformed(evt);
            }
        });

        CidadeOrigemButton.setText("Cidade de Origem");
        CidadeOrigemButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CidadeOrigemButtonActionPerformed(evt);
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButtonCidadeDestino, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(CidadeOrigemButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(HorarioPartButton, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldCidadeOrigem, javax.swing.GroupLayout.DEFAULT_SIZE, 456, Short.MAX_VALUE)
                            .addComponent(jTextFieldCidadeDestino)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextFieldHorarioPart, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButtonHorarioCheg)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldHorarioCheg, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(Titulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
            .addGroup(layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addComponent(SalvarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldCidadeOrigem)
                    .addComponent(CidadeOrigemButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldCidadeDestino)
                    .addComponent(jButtonCidadeDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jTextFieldHorarioPart)
                        .addComponent(HorarioPartButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jTextFieldHorarioCheg, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jButtonHorarioCheg, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 84, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SalvarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(VoltarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(57, 57, 57))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TituloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TituloActionPerformed

    private void jButtonCidadeDestinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCidadeDestinoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonCidadeDestinoActionPerformed

    private void CidadeOrigemButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CidadeOrigemButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CidadeOrigemButtonActionPerformed

    private void VoltarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VoltarButtonActionPerformed
        dispose();
    }//GEN-LAST:event_VoltarButtonActionPerformed

    private void SalvarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalvarButtonActionPerformed
        Trajeto t = new Trajeto();
        t.setOrigem(jTextFieldCidadeOrigem.getText().trim()); 
        t.setDestino(jTextFieldCidadeDestino.getText().trim());
        try {
            DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");

            t.setHoraPartida(java.time.LocalTime.parse(jTextFieldHorarioPart.getText().trim(), formatador));
            t.setHoraChegada(java.time.LocalTime.parse(jTextFieldHorarioCheg.getText().trim(), formatador));

        } catch (DateTimeParseException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                 "Formato de horário inválido!\nUse o formato HH:mm (ex: 08:30).", 
                "Erro de Formatação", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        control.TrajetoControl control = new control.TrajetoControl();
        boolean sucesso = control.atualizar(trajetoEmEdicao, t);

        if (sucesso) {
            javax.swing.JOptionPane.showMessageDialog(this, "Sucesso!");
            dispose();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, 
            "Não foi possível atualizar.\nVerifique se este trajeto já não existe ou se está em uso por algum voo.", 
            "Erro de Banco de Dados", 
            JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_SalvarButtonActionPerformed

    private void HorarioPartButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HorarioPartButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_HorarioPartButtonActionPerformed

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
        CidadeOrigemButton, jButtonCidadeDestino, HorarioPartButton,
        jButtonHorarioCheg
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
        jTextFieldCidadeOrigem, jTextFieldCidadeDestino, jTextFieldHorarioPart,
        jTextFieldHorarioCheg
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
    jTextFieldCidadeDestino.setDisabledTextColor(CINZA);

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
            java.util.logging.Logger.getLogger(TrajetoDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TrajetoDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TrajetoDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TrajetoDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                TrajetoDialog dialog = new TrajetoDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton CidadeOrigemButton;
    private javax.swing.JButton HorarioPartButton;
    private javax.swing.JButton SalvarButton;
    private javax.swing.JButton Titulo;
    private javax.swing.JButton VoltarButton;
    private javax.swing.JButton jButtonCidadeDestino;
    private javax.swing.JButton jButtonHorarioCheg;
    private javax.swing.JTextField jTextFieldCidadeDestino;
    private javax.swing.JTextField jTextFieldCidadeOrigem;
    private javax.swing.JTextField jTextFieldHorarioCheg;
    private javax.swing.JTextField jTextFieldHorarioPart;
    // End of variables declaration//GEN-END:variables
}
