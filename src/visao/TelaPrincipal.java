package visao;

import javax.swing.JOptionPane;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;

public class TelaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());
    
    private GerenciadorVeiculo gerenciadorVeiculo;
    private GerenciadorCliente gerenciadorCliente;
    
    public TelaPrincipal(GerenciadorVeiculo gerenciadorVeiculos, GerenciadorCliente gerenciadorCliente) {
        initComponents();
        this.gerenciadorCliente = gerenciadorCliente;
        this.gerenciadorVeiculo = gerenciadorVeiculos;
        setTitle("FrotaX");
        setResizable(false);
        this.configTelas();
    }
    
    public TelaPrincipal() {
        this(new GerenciadorVeiculo(), new GerenciadorCliente());
    }
    
    private void configTelas() {
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/imagens/Logo.png")).getImage());
        setResizable(false);
        setLocationRelativeTo(this);
    }

   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jButton_GerenciarClientes = new javax.swing.JButton();
        jButton_GerenciarVeiculos = new javax.swing.JButton();
        jButton_Financeiro = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1024, 700));
        setMinimumSize(new java.awt.Dimension(1024, 700));
        setPreferredSize(new java.awt.Dimension(1024, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMaximumSize(new java.awt.Dimension(1024, 700));
        jPanel1.setMinimumSize(new java.awt.Dimension(1024, 700));
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(1024, 700));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel2.setText("FrotaX");

        jButton_GerenciarClientes.setText("Gerenciar Clientes");
        jButton_GerenciarClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_GerenciarClientes.addActionListener(this::jButton_GerenciarClientesActionPerformed);

        jButton_GerenciarVeiculos.setText("Gerenciar Veículos");
        jButton_GerenciarVeiculos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_GerenciarVeiculos.addActionListener(this::jButton_GerenciarVeiculosActionPerformed);

        jButton_Financeiro.setText("Financeiro");
        jButton_Financeiro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Financeiro.addActionListener(this::jButton_FinanceiroActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(448, 448, 448)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton_GerenciarVeiculos)
                    .addComponent(jButton_GerenciarClientes))
                .addGap(455, 455, 455))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(467, 467, 467)
                        .addComponent(jButton_Financeiro))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(438, 438, 438)
                        .addComponent(jLabel2)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(jLabel2)
                .addGap(62, 62, 62)
                .addComponent(jButton_GerenciarClientes)
                .addGap(18, 18, 18)
                .addComponent(jButton_GerenciarVeiculos)
                .addGap(18, 18, 18)
                .addComponent(jButton_Financeiro)
                .addContainerGap(309, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 690));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/TelaLoguin.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setMaximumSize(new java.awt.Dimension(1024, 700));
        jLabel1.setMinimumSize(new java.awt.Dimension(1024, 700));
        jLabel1.setPreferredSize(new java.awt.Dimension(1024, 700));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
        jLabel1.getAccessibleContext().setAccessibleName("");

        getAccessibleContext().setAccessibleName("teste");

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_GerenciarVeiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_GerenciarVeiculosActionPerformed
        TelaCarro telaCarro = new TelaCarro(gerenciadorVeiculo, gerenciadorCliente);
        telaCarro.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton_GerenciarVeiculosActionPerformed

    private void jButton_GerenciarClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_GerenciarClientesActionPerformed
        TelaCliente telaCliente = new TelaCliente(gerenciadorCliente, gerenciadorVeiculo);
        telaCliente.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton_GerenciarClientesActionPerformed

    private void jButton_FinanceiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_FinanceiroActionPerformed
        TelaFinanceiro telaFinanceiro = new TelaFinanceiro(gerenciadorVeiculo, gerenciadorCliente);
        telaFinanceiro.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton_FinanceiroActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Financeiro;
    private javax.swing.JButton jButton_GerenciarClientes;
    private javax.swing.JButton jButton_GerenciarVeiculos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
