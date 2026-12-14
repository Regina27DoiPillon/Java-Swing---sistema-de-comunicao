import javax.swing.*;
import java.awt.*;

public class NovoContato extends JFrame {

    public NovoContato() {
        setTitle("Novo Contato");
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

        JTextField campoNome = new JTextField();
        JTextField campoTelefone = new JTextField();
        JTextArea campoObs = new JTextArea();
        campoObs.setLineWrap(true);
        campoObs.setWrapStyleWord(true);

        adicionarCampo(form, "Nome:", campoNome);
        adicionarCampo(form, "Telefone:", campoTelefone);

        JScrollPane scrollObs = new JScrollPane(campoObs);
        scrollObs.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        adicionarCampo(form, "Observações:", scrollObs);

        JScrollPane scrollForm = new JScrollPane(form);
        scrollForm.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollForm.getVerticalScrollBar().setUnitIncrement(16);

        JPanel principal = new JPanel(new BorderLayout());
        principal.add(topo, BorderLayout.NORTH);
        principal.add(scrollForm, BorderLayout.CENTER);
        add(principal, BorderLayout.CENTER);

        // Rodapé
        JButton btnCancelar = new JButton("cancelar");
        btnCancelar.setPreferredSize(new Dimension(100, 35));
        JButton btnSalvar = new JButton("salvar");
        btnSalvar.setPreferredSize(new Dimension(100, 35));

        btnCancelar.addActionListener(e -> Util.voltarAoHistorico(this));

        btnSalvar.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            String telefone = campoTelefone.getText().trim();

            if (nome.isEmpty() || telefone.isEmpty()) {
                aviso("Nome e telefone são obrigatórios!");
                return;
            }
            if (!telefone.matches("[0-9()+\\-\\s]{8,}")) {
                aviso("Telefone inválido. Use apenas números, espaços, ( ) + e -.");
                return;
            }

            // OBS: ainda não há camada de dados; o contato não é guardado em lugar nenhum.
            JOptionPane.showMessageDialog(this, "Contato " + nome + " salvo com sucesso",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            Util.voltarAoHistorico(this);
        });

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        rodape.setPreferredSize(new Dimension(300, 60));
        rodape.add(btnCancelar);
        rodape.add(btnSalvar);
        add(rodape, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Rótulo + componente, com a mesma borda e alinhamento (antes era código repetido)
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
        SwingUtilities.invokeLater(NovoContato::new);
    }
}