import javax.swing.*;
import java.awt.*;

public class MensagemTexto extends JFrame {

    private static final String PLACEHOLDER = "Escreva...";
    private final JPanel painelMensagens = new JPanel();

    public MensagemTexto() {
        this("Mensagem");
    }

    public MensagemTexto(String contato) {
        setTitle(contato);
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

        // Centro: histórico de mensagens
        painelMensagens.setLayout(new BoxLayout(painelMensagens, BoxLayout.Y_AXIS));
        painelMensagens.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        String[] iniciais = {
            "Vestibulum tempus sagittis nibh et mattis. Mauris et quam non nunc tincidunt porta. Pellentesque mattis aliquet ante.",
            "Tudo sim! E você?",
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Pellentesque porttitor, lorem sed convallis scelerisque, turpis arcu tempus lectus, vel vehicula dolor quam quis quam.",
            "Entendido, obrigado!"
        };
        for (int i = 0; i < iniciais.length; i++) {
            adicionarMensagem(iniciais[i], i % 2 == 1); // índices ímpares = enviadas por mim
        }

        JScrollPane scroll = new JScrollPane(painelMensagens);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        JPanel principal = new JPanel(new BorderLayout());
        principal.add(topo, BorderLayout.NORTH);
        principal.add(scroll, BorderLayout.CENTER);
        add(principal, BorderLayout.CENTER);

        // Rodapé: digitar + enviar
        JTextArea campo = new JTextArea();
        campo.setLineWrap(true);
        campo.setWrapStyleWord(true);
        Util.placeholder(campo, PLACEHOLDER);
        JScrollPane scrollCampo = new JScrollPane(campo);
        scrollCampo.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JButton enviar = new JButton(">");
        enviar.setPreferredSize(new Dimension(60, 50));

        enviar.addActionListener(e -> {
            String texto = campo.getText().trim();
            if (texto.isEmpty() || Util.ehPlaceholder(campo, PLACEHOLDER)) return;

            adicionarMensagem(texto, true);
            campo.setText("");

            // rola para a última mensagem
            SwingUtilities.invokeLater(() -> {
                JScrollBar barra = scroll.getVerticalScrollBar();
                barra.setValue(barra.getMaximum());
            });
        });

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setPreferredSize(new Dimension(300, 50));
        rodape.add(scrollCampo, BorderLayout.CENTER);
        rodape.add(enviar, BorderLayout.EAST);
        add(rodape, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void adicionarMensagem(String texto, boolean enviada) {
        JTextArea m = new JTextArea(texto);
        m.setEditable(false);
        m.setLineWrap(true);
        m.setWrapStyleWord(true);
        m.setMaximumSize(new Dimension(260, Integer.MAX_VALUE));
        m.setAlignmentX(enviada ? Component.RIGHT_ALIGNMENT : Component.LEFT_ALIGNMENT);
        if (enviada) m.setBackground(new Color(220, 235, 255));
        m.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));

        painelMensagens.add(m);
        painelMensagens.add(Box.createRigidArea(new Dimension(0, 8)));
        painelMensagens.revalidate();
        painelMensagens.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MensagemTexto::new);
    }
}