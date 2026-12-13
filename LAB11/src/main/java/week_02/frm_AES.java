package week_02;

import javax.swing.JOptionPane;

public class frm_AES extends javax.swing.JFrame {

    /** Tên người dùng đã Login thành công; null = chưa đăng nhập. */
    private String currentUser = null;

    public frm_AES() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // ===================== GIAO DIỆN =====================
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("AES Cipher - Register / Login");
        getContentPane().setLayout(null);

        jLabel1 = new javax.swing.JLabel("AES-GCM - ĐĂNG KÝ / ĐĂNG NHẬP (SQL SERVER)");
        jLabel1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jLabel1.setBounds(20, 10, 570, 34);
        getContentPane().add(jLabel1);

        jLabel2 = new javax.swing.JLabel("Username:");
        jLabel2.setBounds(20, 55, 100, 22);
        getContentPane().add(jLabel2);

        txt_username = new javax.swing.JTextField("sinhvien01");
        txt_username.setBounds(120, 52, 250, 28);
        getContentPane().add(txt_username);

        jLabel3 = new javax.swing.JLabel("Password:");
        jLabel3.setBounds(20, 90, 100, 22);
        getContentPane().add(jLabel3);

        txt_password = new javax.swing.JPasswordField();
        txt_password.setBounds(120, 87, 250, 28);
        getContentPane().add(txt_password);

        jLabel4 = new javax.swing.JLabel("(ít nhất 8 ký tự)");
        jLabel4.setBounds(380, 90, 210, 22);
        getContentPane().add(jLabel4);

        btn_sql = new javax.swing.JButton("Kết nối SQL Server");
        btn_sql.setBounds(20, 125, 170, 30);
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));
        getContentPane().add(btn_sql);

        btn_register = new javax.swing.JButton("Register");
        btn_register.setBounds(200, 125, 110, 30);
        btn_register.addActionListener(evt -> btn_registerActionPerformed(evt));
        getContentPane().add(btn_register);

        btn_login = new javax.swing.JButton("Login");
        btn_login.setBounds(320, 125, 110, 30);
        btn_login.addActionListener(evt -> btn_loginActionPerformed(evt));
        getContentPane().add(btn_login);

        jLabel5 = new javax.swing.JLabel("Ticket:");
        jLabel5.setBounds(20, 168, 100, 22);
        getContentPane().add(jLabel5);

        txt_ticket = new javax.swing.JTextField("");
        txt_ticket.setEditable(false);
        txt_ticket.setBounds(120, 165, 420, 28);
        getContentPane().add(txt_ticket);

        jLabel6 = new javax.swing.JLabel("Plaintext:");
        jLabel6.setBounds(20, 203, 100, 22);
        getContentPane().add(jLabel6);

        txt_plaintext = new javax.swing.JTextArea();
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setRows(3);
        jScrollPane1 = new javax.swing.JScrollPane(txt_plaintext);
        jScrollPane1.setBounds(20, 228, 570, 70);
        getContentPane().add(jScrollPane1);

        jLabel7 = new javax.swing.JLabel("Key AES:");
        jLabel7.setBounds(20, 311, 100, 22);
        getContentPane().add(jLabel7);

        txt_key = new javax.swing.JTextField("");
        txt_key.setBounds(120, 308, 300, 28);
        getContentPane().add(txt_key);

        jLabel8 = new javax.swing.JLabel("Mật khẩu để tạo khóa AES-256");
        jLabel8.setBounds(430, 311, 260, 22);
        getContentPane().add(jLabel8);

        jLabel9 = new javax.swing.JLabel("Ciphertext:");
        jLabel9.setBounds(20, 346, 100, 22);
        getContentPane().add(jLabel9);

        txt_ciphertext = new javax.swing.JTextArea();
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setRows(3);
        jScrollPane2 = new javax.swing.JScrollPane(txt_ciphertext);
        jScrollPane2.setBounds(20, 371, 570, 70);
        getContentPane().add(jScrollPane2);

        btn_encrypt = new javax.swing.JButton("Encrypt");
        btn_encrypt.setBounds(20, 456, 100, 30);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        getContentPane().add(btn_encrypt);

        btn_decrypt = new javax.swing.JButton("Decrypt");
        btn_decrypt.setBounds(130, 456, 100, 30);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        getContentPane().add(btn_decrypt);

        btn_save = new javax.swing.JButton("Save File");
        btn_save.setBounds(240, 456, 120, 30);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        getContentPane().add(btn_save);

        btn_open = new javax.swing.JButton("Open File");
        btn_open.setBounds(370, 456, 120, 30);
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        getContentPane().add(btn_open);

        lbl_status = new javax.swing.JLabel("Sẵn sàng.");
        lbl_status.setBounds(20, 496, 570, 36);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(610, 545));
        pack();
    }

    // ===================== SỰ KIỆN =====================
    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String user = txt_username.getText().trim();
            UserDao.register(user, txt_password.getPassword());
            HistoryDao.tryInsert("AES", "REGISTER", user, 0, 0);
            lbl_status.setText("Register thành công: " + user + ". Bấm Login để đăng nhập.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String user = txt_username.getText().trim();
            if (UserDao.login(user, txt_password.getPassword())) {
                currentUser = user;
                txt_ticket.setText(UserDao.newTicket());
                HistoryDao.tryInsert("AES", "LOGIN", user, 0, 0);
                lbl_status.setText("Login thành công: " + user + ". Có thể dùng Encrypt/Decrypt.");
            } else {
                currentUser = null;
                txt_ticket.setText("");
                JOptionPane.showMessageDialog(this, "Sai username hoặc mật khẩu.",
                        "Login thất bại", JOptionPane.ERROR_MESSAGE);
            }
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES.");
            return;
        }
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = AESCipher.encrypt(plaintext, txt_key.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa AES. " + HistoryDao.tryInsert("AES", "ENCRYPT", currentUser,
                    plaintext.length(), ciphertext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES.");
            return;
        }
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = AESCipher.decrypt(ciphertext, txt_key.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã AES. " + HistoryDao.tryInsert("AES", "DECRYPT", currentUser,
                    ciphertext.length(), plaintext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.saveText(this, txt_ciphertext, "aes_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu tệp: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở tệp: " + path);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_AES().setVisible(true));
    }

    // ===================== KHAI BÁO BIẾN =====================
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txt_username;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_register;
    private javax.swing.JButton btn_login;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField txt_ticket;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextArea txt_plaintext;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JTextField txt_key;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextArea txt_ciphertext;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton btn_encrypt;
    private javax.swing.JButton btn_decrypt;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_open;
    private javax.swing.JLabel lbl_status;
}
