import java.util.HashMap;
import java.util.Map;

public class Usuarios {
    private static final Map<String, String> contas = new HashMap<>();

    static {
        contas.put("admin", "123"); // usuário de teste
    }

    public static boolean existe(String login) {
        return contas.containsKey(login);
    }

    public static boolean cadastrar(String login, String senha) {
        if (existe(login)) return false;
        contas.put(login, senha);
        return true;
    }

    public static boolean validar(String login, String senha) {
        return senha.equals(contas.get(login));
    }
}