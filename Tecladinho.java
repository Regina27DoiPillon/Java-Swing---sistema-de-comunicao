import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Font;

public class Tecladinho {
    private static final String NUMERO_VALIDO = "40028922"; // número de demonstração

    private JTextField visor;
    private JLabel labelCorrespondencia;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Tecladinho().abrir());
    }

    // Monta e exibe a janela do teclado (chamado pelo Historico)
    public void abrir() {
        JFrame janela = new JFrame("Tecladinho");
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // fecha só esta janela
        janela.setResizable(false);

        JPanel conteudo = new JPanel();
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));
        conteudo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        conteudo.add(criarSuperior());
        conteudo.add(Box.createVerticalStrut(10));
        conteudo.add(criarTeclado());
        conteudo.add(Box.createVerticalStrut(10));
        conteudo.add(criarInferior());

        janela.setContentPane(conteudo);
        janela.pack();
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }

    // Visor + label de correspondência
    private JPanel criarSuperior() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        visor = new JTextField();
        visor.setEditable(false);
        visor.setFont(new Font("Arial", Font.BOLD, 32));
        visor.setHorizontalAlignment(JTextField.CENTER);

        labelCorrespondencia = new JLabel(" ");
        labelCorrespondencia.setHorizontalAlignment(SwingConstants.CENTER);
        labelCorrespondencia.setForeground(new Color(255, 165, 0));

        painel.add(visor);
        painel.add(Box.createVerticalStrut(6));
        painel.add(labelCorrespondencia);
        return painel;
    }

    // Teclado: 4 linhas de 3 botões
    private JPanel criarTeclado() {
        JPanel painelTeclado = new JPanel();
        painelTeclado.setLayout(new BoxLayout(painelTeclado, BoxLayout.Y_AXIS));

        String[] teclas = {"1","2","3","4","5","6","7","8","9","*","0","#"};
        int idx = 0;
        for (int row = 0; row < 4; row++) {
            JPanel linha = new JPanel();
            linha.setLayout(new BoxLayout(linha, BoxLayout.X_AXIS));

            for (int col = 0; col < 3; col++) {
                linha.add(criarBotao(teclas[idx++]));
                if (col < 2) linha.add(Box.createHorizontalStrut(6));
            }
            painelTeclado.add(linha);
            if (row < 3) painelTeclado.add(Box.createVerticalStrut(6));
        }
        return painelTeclado;
    }

    private JButton criarBotao(String texto) {
        JButton b = new JButton(texto);
        b.setFont(b.getFont().deriveFont(20f));
        b.addActionListener(e -> adicionarDigito(texto));
        return b;
    }

    // Botões "Ligar" e "Apagar"
    private JPanel criarInferior() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.X_AXIS));

        JButton ligar = new JButton("Ligar");
        ligar.addActionListener(e -> realizarChamada());
        JButton apagar = new JButton("Apagar");
        apagar.addActionListener(e -> apagarUltimoDigito());

        p.add(ligar);
        p.add(Box.createHorizontalStrut(8));
        p.add(apagar);
        return p;
    }

    private void adicionarDigito(String digito) {
        visor.setText(visor.getText() + digito);
        atualizarCorrespondencia();
    }

    private void apagarUltimoDigito() {
        String t = visor.getText();
        if (!t.isEmpty()) visor.setText(t.substring(0, t.length() - 1));
        atualizarCorrespondencia();
    }

    private void atualizarCorrespondencia() {
        boolean confere = NUMERO_VALIDO.equals(visor.getText());
        labelCorrespondencia.setText(confere ? "*correspondencia*" : " ");
    }

    private void realizarChamada() {
        String t = visor.getText();
        if (t.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Digite um número antes de ligar.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String msg = NUMERO_VALIDO.equals(t) ? "Ligação Feita Com Sucesso" : "Ligação Feita. Ninguém atendeu";
        JOptionPane.showMessageDialog(null, msg, "Chamada", JOptionPane.INFORMATION_MESSAGE);
    }
}