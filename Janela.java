import javax.swing.*;
import java.awt.*;

public class Janela extends JFrame {
    public Janela() {
        setTitle("Login");
        setSize(300, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel painelLogin = new JPanel(null);

        JLabel lblLogin = new JLabel("Digite seu email/telefone:");
        lblLogin.setBounds(50, 50, 200, 20);
        JTextField campoLogin = new JTextField();
        campoLogin.setBounds(50, 75, 200, 28);

        JLabel lblSenha = new JLabel("Digite sua senha:");
        lblSenha.setBounds(50, 120, 200, 20);
        JPasswordField campoSenha = new JPasswordField();
        campoSenha.setBounds(50, 145, 200, 28);

        JButton entrar = new JButton("Entrar");
        entrar.setBounds(50, 220, 200, 40);

        JButton criarConta = new JButton("Criar conta");
        criarConta.setBounds(50, 280, 200, 40);

        entrar.addActionListener(e -> {
            String login = campoLogin.getText().trim();
            String senha = new String(campoSenha.getPassword());

            if (login.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha login e senha!",
                        "Campos vazios", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!Usuarios.validar(login, senha)) {
                JOptionPane.showMessageDialog(this, "Login ou senha incorretos.",
                        "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            new Historico().setVisible(true);
            dispose();
        });

        criarConta.addActionListener(e -> {
            new Cadastro();
            dispose();
        });

        painelLogin.add(lblLogin);
        painelLogin.add(campoLogin);
        painelLogin.add(lblSenha);
        painelLogin.add(campoSenha);
        painelLogin.add(entrar);
        painelLogin.add(criarConta);

        add(painelLogin);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Janela::new);
    }
}