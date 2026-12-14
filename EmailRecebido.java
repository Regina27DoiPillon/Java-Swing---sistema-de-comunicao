import javax.swing.*;
import java.awt.*;

public class EmailRecebido extends JFrame {

    private static final String PLACEHOLDER = "Responder...";

    public EmailRecebido() {
        this("Email Recebido");
    }

    public EmailRecebido(String remetente) {
        setTitle("Email de " + remetente);
        setSize(300, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // Topo: voltar
        JButton voltar = new JButton("voltar");
        voltar.setPreferredSize(new Dimension(80, 30));
        voltar.addActionListener(e -> Util.voltarAoHistorico(this));
        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.add(voltar);

        // Centro: corpo do e-mail (somente leitura)
        JTextArea corpo = new JTextArea(
            "Donec sagittis, nibh sed egestas placerat, sem mi fermentum neque, sit amet ornare tortor orci ac erat. "
          + "Sed justo elit, aliquet ac ultricies non, volutpat non lectus.\n\n"
          + "Quisque rutrum, dolor et congue ultricies, nulla orci vulputate mi, eget rutrum quam nibh ut massa. "
          + "Aliquam convallis semper neque.");
        corpo.setEditable(false);
        corpo.setLineWrap(true);
        corpo.setWrapStyleWord(true);
        corpo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));

        JScrollPane scroll = new JScrollPane(corpo);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JPanel principal = new JPanel(new BorderLayout());
        principal.add(topo, BorderLayout.NORTH);
        principal.add(scroll, BorderLayout.CENTER);
        add(principal, BorderLayout.CENTER);

        // Rodapé: resposta
        JTextArea resposta = new JTextArea();
        resposta.setLineWrap(true);
        resposta.setWrapStyleWord(true);
        Util.placeholder(resposta, PLACEHOLDER);
        JScrollPane scrollResposta = new JScrollPane(resposta);
        scrollResposta.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JButton enviar = new JButton(">");
        enviar.setPreferredSize(new Dimension(60, 60));
        enviar.addActionListener(e -> {
            String texto = resposta.getText().trim();
            if (texto.isEmpty() || Util.ehPlaceholder(resposta, PLACEHOLDER)) {
                JOptionPane.showMessageDialog(this, "Escreva uma resposta antes de enviar.",
                        "Campo vazio", JOptionPane.WARNING_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Resposta enviada para " + remetente + "!",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            resposta.setText("");
        });

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setPreferredSize(new Dimension(300, 60));
        rodape.add(scrollResposta, BorderLayout.CENTER);
        rodape.add(enviar, BorderLayout.EAST);
        add(rodape, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EmailRecebido::new);
    }
}