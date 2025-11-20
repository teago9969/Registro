package registro;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistroFrame extends JFrame {

    public RegistroFrame() {

        setTitle("Registro de Conta");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        Color verde = new Color(46, 204, 113);
        Color preto = new Color(30, 30, 30);
        Color branco = Color.white;
        Color vermelho = new Color(231, 76, 60);

        JPanel panel = new JPanel();
        panel.setBackground(preto);
        panel.setBounds(0, 0, 400, 600);
        panel.setLayout(null);

        JLabel titulo = new JLabel("Registrar Conta");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(verde);
        titulo.setBounds(110, 20, 300, 30);
        panel.add(titulo);

        // Usuário
        JLabel lblUser = new JLabel("Usuário:");
        lblUser.setForeground(branco);
        lblUser.setBounds(50, 70, 200, 20);
        panel.add(lblUser);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(50, 90, 300, 30);
        txtUser.setBackground(branco);
        txtUser.setForeground(preto);
        panel.add(txtUser);

        // Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(branco);
        lblEmail.setBounds(50, 130, 200, 20);
        panel.add(lblEmail);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(50, 150, 300, 30);
        txtEmail.setBackground(branco);
        txtEmail.setForeground(preto);
        panel.add(txtEmail);

        // Senha
        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setForeground(branco);
        lblSenha.setBounds(50, 190, 200, 20);
        panel.add(lblSenha);

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setBounds(50, 210, 300, 30);
        txtSenha.setBackground(branco);
        txtSenha.setForeground(preto);
        panel.add(txtSenha);

        // Regiao
        JLabel lblRegiao = new JLabel("Região:");
        lblRegiao.setForeground(branco);
        lblRegiao.setBounds(50, 250, 200, 20);
        panel.add(lblRegiao);

        JTextField txtRegiao = new JTextField();
        txtRegiao.setBounds(50, 270, 300, 30);
        txtRegiao.setBackground(branco);
        txtRegiao.setForeground(preto);
        panel.add(txtRegiao);

        // Municipio
        JLabel lblMunicipio = new JLabel("Município:");
        lblMunicipio.setForeground(branco);
        lblMunicipio.setBounds(50, 310, 200, 20);
        panel.add(lblMunicipio);

        JTextField txtMunicipio = new JTextField();
        txtMunicipio.setBounds(50, 330, 300, 30);
        txtMunicipio.setBackground(branco);
        txtMunicipio.setForeground(preto);
        panel.add(txtMunicipio);

        // Estado
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setForeground(branco);
        lblEstado.setBounds(50, 370, 200, 20);
        panel.add(lblEstado);

        JTextField txtEstado = new JTextField();
        txtEstado.setBounds(50, 390, 300, 30);
        txtEstado.setBackground(branco);
        txtEstado.setForeground(preto);
        panel.add(txtEstado);

        // Botão Registrar
        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(50, 450, 300, 40);
        btnRegistrar.setBackground(verde);
        btnRegistrar.setForeground(preto);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(btnRegistrar);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String usuario = txtUser.getText();
                String email = txtEmail.getText();
                String senha = String.valueOf(txtSenha.getPassword());
                String regiao = txtRegiao.getText();
                String municipio = txtMunicipio.getText();
                String estado = txtEstado.getText();

                if (usuario.isEmpty() || email.isEmpty() || senha.isEmpty() ||
                        regiao.isEmpty() || municipio.isEmpty() || estado.isEmpty()) {

                    JOptionPane.showMessageDialog(null,
                            "Preencha todos os campos!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(null,
                        "Conta registrada com sucesso!\n\n"
                        + "Usuário: " + usuario + "\n"
                        + "Região: " + regiao + "\n"
                        + "Município: " + municipio + "\n"
                        + "Estado: " + estado,
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Botão Cancelar
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(50, 500, 300, 35);
        btnCancelar.setBackground(vermelho);
        btnCancelar.setForeground(branco);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(btnCancelar);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RegistroFrame();
    }
}
