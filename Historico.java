import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class Historico extends JFrame {

    static class Contato {
        String nome;
        String tipo;
        boolean favorito;

        Contato(String nome, String tipo, boolean favorito) {
            this.nome = nome;
            this.tipo = tipo;
            this.favorito = favorito;
        }
    }

    // Agrupa tudo o que pertence a uma aba (antes eram 3 variáveis soltas por aba)
    private static class Aba {
        final String nome;
        final ArrayList<Contato> dados = new ArrayList<>();
        final JPanel lista = new JPanel();
        final JToggleButton toggleFav = new JToggleButton("off");
        final JTextField campoPesquisa = new JTextField();

        Aba(String nome) {
            this.nome = nome;
        }
    }

    private final Aba whatsapp = new Aba("whatsapp");
    private final Aba email = new Aba("email");
    private final Aba ligar = new Aba("ligar");

    public Historico() {
        setTitle("App Contatos");
        setSize(400, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);

        popularDados();

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("whatsapp", criarAba(whatsapp));
        abas.addTab("email", criarAba(email));
        abas.addTab("ligar", criarAba(ligar));
        add(abas);
    }

    private void popularDados() {
        email.dados.add(new Contato("Ana Silva", "enviado", true));
        email.dados.add(new Contato("Carlos Souza", "recebido", false));
        email.dados.add(new Contato("Ana Silva", "enviado", true));
        email.dados.add(new Contato("Bruno Lima", "recebido", true));
        email.dados.add(new Contato("Carlos Souza", "enviado", false));
        email.dados.add(new Contato("Daniela Rocha", "recebido", false));
        email.dados.add(new Contato("Ana Silva", "recebido", true));

        whatsapp.dados.add(new Contato("Fernando Alves", "enviado", false));
        whatsapp.dados.add(new Contato("Gabriela Costa", "recebido", true));
        whatsapp.dados.add(new Contato("Fernando Alves", "recebido", false));
        whatsapp.dados.add(new Contato("Helena Martins", "enviado", true));

        ligar.dados.add(new Contato("Igor Pereira", "enviado", true));
        ligar.dados.add(new Contato("Julia Santos", "recebido", false));
        ligar.dados.add(new Contato("Igor Pereira", "recebido", true));
    }

    private JPanel criarAba(Aba aba) {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(Color.BLACK);

        // ---- Topo: favoritos + pesquisa ----
        JPanel topo = new JPanel();
        topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));
        topo.setBackground(Color.BLACK);
        topo.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        topo.add(criarRotulo("favoritos"));
        topo.add(Box.createVerticalStrut(5));

        JToggleButton toggle = aba.toggleFav;
        toggle.setPreferredSize(new Dimension(150, 35));
        toggle.setMaximumSize(new Dimension(150, 35));
        toggle.setAlignmentX(Component.CENTER_ALIGNMENT);
        toggle.setBackground(new Color(50, 50, 50));
        toggle.setForeground(Color.WHITE);
        toggle.setFocusPainted(false);
        toggle.setBorder(new EmptyBorder(5, 15, 5, 15));
        toggle.addActionListener(e -> {
            boolean on = toggle.isSelected();
            toggle.setText(on ? "on" : "off");
            toggle.setBackground(on ? new Color(0, 150, 0) : new Color(50, 50, 50));
            atualizar(aba);
        });
        topo.add(toggle);
        topo.add(Box.createVerticalStrut(10));

        topo.add(criarRotulo("pesquisar"));
        topo.add(Box.createVerticalStrut(5));

        JTextField pesquisa = aba.campoPesquisa;
        pesquisa.setPreferredSize(new Dimension(250, 35));
        pesquisa.setMaximumSize(new Dimension(250, 35));
        pesquisa.setAlignmentX(Component.CENTER_ALIGNMENT);
        pesquisa.setBackground(new Color(50, 50, 50));
        pesquisa.setForeground(Color.WHITE);
        pesquisa.setCaretColor(Color.WHITE);
        pesquisa.setHorizontalAlignment(JTextField.CENTER);
        pesquisa.setBorder(new EmptyBorder(5, 10, 5, 10));
        pesquisa.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                atualizar(aba);
            }
        });
        topo.add(pesquisa);

        painel.add(topo, BorderLayout.NORTH);

        // ---- Centro: lista ----
        aba.lista.setLayout(new BoxLayout(aba.lista, BoxLayout.Y_AXIS));
        aba.lista.setBackground(Color.BLACK);
        aba.lista.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JScrollPane scroll = new JScrollPane(aba.lista);
        scroll.getViewport().setBackground(Color.BLACK);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        painel.add(scroll, BorderLayout.CENTER);

        // ---- Rodapé: ações ----
        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        inferior.setBackground(Color.BLACK);
        inferior.setBorder(new CompoundBorder(
                new LineBorder(Color.WHITE, 2, true),
                new EmptyBorder(5, 10, 5, 10)));

        String textoNovo = aba == email ? "novo rascunho"
                : aba == whatsapp ? "novo contato" : "nova ligação";

        JButton btnNovo = criarBotaoAcao(textoNovo);
        JButton btnExportar = criarBotaoAcao("exportar");
        JButton btnSair = criarBotaoAcao("sair");

        btnNovo.addActionListener(e -> novo(aba));
        btnExportar.addActionListener(e -> exportar(aba));
        btnSair.addActionListener(e -> System.exit(0));

        inferior.add(btnNovo);
        inferior.add(btnExportar);
        inferior.add(btnSair);
        painel.add(inferior, BorderLayout.SOUTH);

        atualizar(aba);
        return painel;
    }

    private void novo(Aba aba) {
        if (aba == email) {
            new RascunhoEmail();
            dispose();
        } else if (aba == whatsapp) {
            new NovoContato();
            dispose();
        } else {
            new Tecladinho().abrir(); // teclado abre em janela própria
        }
    }

    private void atualizar(Aba aba) {
        aba.lista.removeAll();

        boolean soFavoritos = aba.toggleFav.isSelected();
        String termo = aba.campoPesquisa.getText().trim().toLowerCase();

        for (Contato c : aba.dados) {
            if (soFavoritos && !c.favorito) continue;
            if (!termo.isEmpty() && !c.nome.toLowerCase().contains(termo)) continue;

            JButton btn = new JButton(c.nome);
            btn.setPreferredSize(new Dimension(320, 45));
            btn.setMaximumSize(new Dimension(320, 45));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusPainted(false);
            btn.setBorder(new EmptyBorder(5, 15, 5, 15));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("SansSerif", Font.PLAIN, 14));

            if (aba == email) {
                btn.setBackground(c.tipo.equals("enviado")
                        ? new Color(30, 80, 180)    // azul
                        : new Color(180, 160, 30)); // amarelo
            } else {
                btn.setBackground(new Color(50, 50, 50));
            }

            btn.setToolTipText(c.nome + " - " + c.tipo + (c.favorito ? " *" : ""));

            if (aba == whatsapp) {
                btn.addActionListener(e -> {
                    new MensagemTexto(c.nome);
                    dispose();
                });
            } else if (aba == email) {
                btn.addActionListener(e -> {
                    new EmailRecebido(c.nome);
                    dispose();
                });
            }

            aba.lista.add(btn);
            aba.lista.add(Box.createVerticalStrut(5));
        }

        aba.lista.revalidate();
        aba.lista.repaint();
    }

    private void exportar(Aba aba) {
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("historico_" + aba.nome + ".txt"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        try (PrintWriter pw = new PrintWriter(fc.getSelectedFile(), "UTF-8")) {
            for (Contato c : aba.dados) {
                pw.println(c.nome + ";" + c.tipo + ";" + (c.favorito ? "favorito" : ""));
            }
            JOptionPane.showMessageDialog(this, "Histórico exportado!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao exportar: " + ex.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JLabel criarRotulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(Color.WHITE);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    private JButton criarBotaoAcao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(50, 50, 50));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 20, 8, 20));
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Historico().setVisible(true));
    }
}