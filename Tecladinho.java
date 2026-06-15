/*Imports Organizados funcionam da mesma forma que " import javax.swing.*; " */
// Importa classes específicas do pacote javax.swing para construir a interface gráfica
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

public class Tecladinho {
    private static final String NUMERO_VALIDO = "40028922"; // Constante que armazena o número especial que ativa a "correspondência"
    
    private JTextField visor;           // Campo de texto que mostra os dígitos digitados (como visor de telefone)
    private JLabel labelCorrespondencia; // Label que exibe "*correspondencia*" quando o número válido é digitado
    private JPanel painelTeclado;       // Painel que contém todos os botões do teclado numérico
    private String modo = "Ligar";      // Controle de estado (atualmente só "Ligar" está implementado)

    public static void main(String[] args) {
        // SwingUtilities.invokeLater garante que a interface seja criada na Thread de Eventos do Swing (boa prática para evitar problemas de concorrência)
        SwingUtilities.invokeLater(() -> new Tecladinho().criarInterface());
    }

    // Método responsável por montar toda a janela principal da aplicação
    private void criarInterface() {
        JFrame janela = new JFrame("Tecladinho");           // Cria a janela principal com título
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Define que fechar a janela encerra o programa
        janela.setResizable(false);                         // Impede que o usuário redimensione a janela

        JPanel conteudo = new JPanel();
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS)); // Layout vertical para empilhar os painéis
        conteudo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Adiciona margem interna ao redor do conteúdo
//O método .add() em Java é usado para inserir elementos em uma coleção, como um ArrayList. Ele permite adicionar um item no final da lista ou em um índice específico, redimensionando o array dinamicamente conforme necessário
        conteudo.add(criarSuperior());
        conteudo.add(Box.createVerticalStrut(10)); // Espaçamento vertical entre os painéis
        conteudo.add(criarTeclado());
        conteudo.add(Box.createVerticalStrut(10));
        conteudo.add(criarInferior());

        janela.setContentPane(conteudo);   // Define o painel como conteúdo da janela
        janela.pack();                     // Ajusta o tamanho da janela automaticamente conforme o conteúdo
        janela.setLocationRelativeTo(null); // Centraliza a janela na tela
        janela.setVisible(true);           // Torna a janela visível
    }

    // Cria o painel superior com o visor e o label de correspondência
    private JPanel criarSuperior() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS)); // Layout vertical para visor + label

        visor = new JTextField();
        visor.setEditable(false);                    // Impede que o usuário digite diretamente no campo (só via botões)
        visor.setFont(new javax.swing.plaf.FontUIResource("Arial", javax.swing.plaf.FontUIResource.BOLD, 32)); // Fonte grande e em negrito
        visor.setHorizontalAlignment(JTextField.CENTER); // Centraliza o texto no visor

        labelCorrespondencia = new JLabel(" ");
        labelCorrespondencia.setHorizontalAlignment(SwingConstants.CENTER); // Centraliza o texto do label
        labelCorrespondencia.setForeground(new javax.swing.plaf.ColorUIResource(255, 165, 0)); // Cor laranja

        painel.add(visor);
        painel.add(Box.createVerticalStrut(6)); // Espaçamento entre visor e label
        painel.add(labelCorrespondencia);

        return painel;
    }

    // Cria o painel do teclado numérico com 4 linhas de 3 botões
    private JPanel criarTeclado() {
        painelTeclado = new JPanel();
        painelTeclado.setLayout(new BoxLayout(painelTeclado, BoxLayout.Y_AXIS)); // Layout vertical para as linhas

        String[] teclas = {"1","2","3","4","5","6","7","8","9","*","0","#"};
        int idx = 0;
        for (int row = 0; row < 4; row++) {
            JPanel rowPanel = new JPanel();
            rowPanel.setLayout(new BoxLayout(rowPanel, BoxLayout.X_AXIS)); // Layout horizontal para cada linha de botões
            
            for (int col = 0; col < 3; col++) {
                String t = teclas[idx++];
                JButton b = criarBotao(t);
                rowPanel.add(b);
                if (col < 2) rowPanel.add(Box.createHorizontalStrut(6)); // Espaçamento entre botões
            }
            painelTeclado.add(rowPanel);
            if (row < 3) painelTeclado.add(Box.createVerticalStrut(6)); // Espaçamento entre linhas
        }
        return painelTeclado;
    }

    // Cria um botão individual do teclado e configura seu evento
    private JButton criarBotao(String texto) {
        JButton b = new JButton(texto);
        b.setFont(b.getFont().deriveFont(20f)); // Aumenta o tamanho da fonte do botão
        // Adiciona um ActionListener que chama o método adicionarDigito quando o botão for clicado
        b.addActionListener(e -> adicionarDigito(texto));
        return b;
    }

    // Cria o painel inferior com os botões "Ligar" e "Apagar"
    private JPanel criarInferior() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.X_AXIS)); // Layout horizontal para os dois botões

        JButton ligar = new JButton("Ligar");
        ligar.addActionListener(e -> realizarChamada()); // Chama o método de realizar chamada ao clicar
        JButton apagar = new JButton("Apagar");
        apagar.addActionListener(e -> apagarUltimoDigito()); // Chama o método de apagar ao clicar

        p.add(ligar);
        p.add(Box.createHorizontalStrut(8)); // Espaçamento entre os botões
        p.add(apagar);
        return p;
    }

    // Adiciona um dígito ao visor (só funciona quando o modo é "Ligar")
    //O equals()método em Java éUsado para comparar o conteúdo lógico de dois objetos quanto à igualdade.Isso difere do ==operador, que verifica se duas referências de objeto apontam exatamente para o mesmo local na memória.
    private void adicionarDigito(String digito) {
        if (!"Ligar".equals(modo)) return;
        visor.setText(visor.getText() + digito); // Concatena o dígito no final do texto atual
        atualizarCorrespondencia();
    }

    // Remove o último dígito do visor
    private void apagarUltimoDigito() {
        if (!"Ligar".equals(modo)) return;
        String t = visor.getText();
        if (!t.isEmpty()) visor.setText(t.substring(0, t.length() - 1)); // Remove o último caractere
        atualizarCorrespondencia();
    }

    // Atualiza o label de correspondência conforme o número digitado
    private void atualizarCorrespondencia() {
        String t = visor.getText();
        if ("Ligar".equals(modo) && NUMERO_VALIDO.equals(t)) {
            labelCorrespondencia.setText("*correspondencia*");
            labelCorrespondencia.setVisible(true);
        } else {
            labelCorrespondencia.setText(" ");
            labelCorrespondencia.setVisible(false);
        }
    }

    // Realiza a "chamada" e exibe mensagem de resultado
    private void realizarChamada() {
        if (!"Ligar".equals(modo)) {
            JOptionPane.showMessageDialog(null, "Vá para a aba ligar para discar.", "Erro", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String t = visor.getText();
        String msg = NUMERO_VALIDO.equals(t) ? "Ligação Feita Com Sucesso" : "Ligação Feita. Ninguém atendeu";
        JOptionPane.showMessageDialog(null, msg, "Chamada", JOptionPane.INFORMATION_MESSAGE);
    }
}
