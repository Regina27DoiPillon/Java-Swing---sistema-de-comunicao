import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class Util {

    // Simula placeholder: texto cinza que some ao focar e volta se o campo ficar vazio
    public static void placeholder(JTextComponent campo, String texto) {
        campo.setText(texto);
        campo.setForeground(Color.GRAY);
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (ehPlaceholder(campo, texto)) {
                    campo.setText("");
                    campo.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (campo.getText().isEmpty()) {
                    campo.setText(texto);
                    campo.setForeground(Color.GRAY);
                }
            }
        });
    }

    public static boolean ehPlaceholder(JTextComponent campo, String texto) {
        return campo.getText().equals(texto) && Color.GRAY.equals(campo.getForeground());
    }

    // Abre o Historico e fecha a janela atual
    public static void voltarAoHistorico(JFrame atual) {
        new Historico().setVisible(true);
        atual.dispose();
    }
}