import javax.swing.*;
import java.awt.*;

public class RascunhoEmail extends JFrame {

    public RascunhoEmail() {
        setTitle("Novo Rascunho");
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

        // Formulário
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JTextField campoPara = new JTextField();
        JTextField campoAssunto = new JTextField();
        JTextArea corpo = new JTextArea();
        corpo.setLineWrap(true);
        corpo.setWrapStyleWord(true);

        adicionarCampo(form, "Para:", campoPara);
        adicionarCampo(form, "Assunto:", campoAssunto);

        JScrollPane scrollCorpo = new JScrollPane(corpo);
        scrollCorpo.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        adicionarCampo(form, "Mensagem:", scrollCorpo);

        JScrollPane scrollForm = new JScrollPane(form);
        scrollForm.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollForm.getVerticalScrollBar().setUnitIncrement(16);

        JPanel principal = new JPanel(new BorderLayout());
        principal.add(topo, BorderLayout.NORTH);
        principal.add(scrollForm, BorderLayout.CENTER);
        add(principal, BorderLayout.CENTER);

        // Rodapé
        JButton btnSalvar = new JButton("salvar rascunho");
        btnSalvar.setPreferredSize(new Dimension(120, 35));
        JButton btnEnviar = new JButton("enviar");
        btnEnviar.setPreferredSize(new Dimension(100, 35));

        btnSalvar.addActionListener(e -> {
            boolean vazio = campoPara.getText().trim().isEmpty()
                    && campoAssunto.getText().trim().isEmpty()
                    && corpo.getText().trim().isEmpty();
            if (vazio) {
                aviso("Não há nada para salvar.");
                return;
            }
            // OBS: ainda não há camada de dados; o rascunho não é guardado.
            JOptionPane.showMessageDialog(this, "Rascunho salvo com sucesso!",
                    "Salvo", JOptionPane.INFORMATION_MESSAGE);
            Util.voltarAoHistorico(this);
        });

        btnEnviar.addActionListener(e -> {
            String para = campoPara.getText().trim();
            String assunto = campoAssunto.getText().trim();
            String mensagem = corpo.getText().trim();

            if (para.isEmpty() || assunto.isEmpty() || mensagem.isEmpty()) {
                aviso("Preencha todos os campos antes de enviar!");
                return;
            }
            if (!para.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                aviso("Endereço de e-mail inválido no campo \"Para\".");
                return;
            }
            JOptionPane.showMessageDialog(this, "Email enviado para " + para + "!",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            Util.voltarAoHistorico(this);
        });

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        rodape.setPreferredSize(new Dimension(300, 60));
        rodape.add(btnSalvar);
        rodape.add(btnEnviar);
        add(rodape, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void adicionarCampo(JPanel form, String rotulo, JComponent campo) {
        JLabel lbl = new JLabel(rotulo);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (campo instanceof JTextField) {
            campo.setMaximumSize(new Dimension(260, 30));
            campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY, 1),
                    BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        } else {
            campo.setMaximumSize(new Dimension(260, Integer.MAX_VALUE));
        }

        form.add(lbl);
        form.add(Box.createVerticalStrut(3));
        form.add(campo);
        form.add(Box.createVerticalStrut(10));
    }

    private void aviso(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RascunhoEmail::new);
    }
}