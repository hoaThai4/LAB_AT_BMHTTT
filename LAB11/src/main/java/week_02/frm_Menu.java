package week_02;

import javax.swing.JOptionPane;

public class frm_Menu extends javax.swing.JFrame {

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 2 - Mã hóa đối xứng hiện đại");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        jLabel1.setBounds(20, 10, 640, 38);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Chọn một bài để mở form tương ứng:");
        jLabel2.setBounds(20, 52, 640, 22);
        getContentPane().add(jLabel2);

        btn_des = new javax.swing.JButton("2.1 DES");
        btn_des.setBounds(20, 85, 200, 30);
        btn_des.addActionListener(evt -> btn_desActionPerformed(evt));
        getContentPane().add(btn_des);

        btn_tripledes = new javax.swing.JButton("2.2 TripleDES");
        btn_tripledes.setBounds(235, 85, 200, 30);
        btn_tripledes.addActionListener(evt -> btn_tripledesActionPerformed(evt));
        getContentPane().add(btn_tripledes);

        btn_aes = new javax.swing.JButton("2.3 AES + Login");
        btn_aes.setBounds(450, 85, 200, 30);
        btn_aes.addActionListener(evt -> btn_aesActionPerformed(evt));
        getContentPane().add(btn_aes);

        btn_rc4 = new javax.swing.JButton("2.4 RC4");
        btn_rc4.setBounds(20, 127, 200, 30);
        btn_rc4.addActionListener(evt -> btn_rc4ActionPerformed(evt));
        getContentPane().add(btn_rc4);

        btn_twofish = new javax.swing.JButton("2.5 Twofish");
        btn_twofish.setBounds(235, 127, 200, 30);
        btn_twofish.addActionListener(evt -> btn_twofishActionPerformed(evt));
        getContentPane().add(btn_twofish);

        btn_aesctr = new javax.swing.JButton("2.6 Nâng cao - AES-CTR");
        btn_aesctr.setBounds(450, 127, 200, 30);
        btn_aesctr.addActionListener(evt -> btn_aesctrActionPerformed(evt));
        getContentPane().add(btn_aesctr);

        btn_sql = new javax.swing.JButton("Kết nối SQL Server");
        btn_sql.setBounds(20, 169, 200, 30);
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));
        getContentPane().add(btn_sql);

        btn_history = new javax.swing.JButton("Xem lịch sử");
        btn_history.setBounds(235, 169, 200, 30);
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));
        getContentPane().add(btn_history);

        jLabel3 = new javax.swing.JLabel("Bài nâng cao 02 (AES-CBC) viết bằng Python: chạy tệp aes_cbc_gui.py.");
        jLabel3.setBounds(20, 215, 640, 22);
        getContentPane().add(jLabel3);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 250));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_desActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_DES().setVisible(true);
    }

    private void btn_tripledesActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_TripleDES().setVisible(true);
    }

    private void btn_aesActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_AES().setVisible(true);
    }

    private void btn_rc4ActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_RC4().setVisible(true);
    }

    private void btn_twofishActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_Twofish().setVisible(true);
    }

    private void btn_aesctrActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_AES_CTR().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton btn_des;
    private javax.swing.JButton btn_tripledes;
    private javax.swing.JButton btn_aes;
    private javax.swing.JButton btn_rc4;
    private javax.swing.JButton btn_twofish;
    private javax.swing.JButton btn_aesctr;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_history;
    private javax.swing.JLabel jLabel3;
}
