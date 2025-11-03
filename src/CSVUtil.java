import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CSVUtil {
    public static List<String[]> lerCSV(String caminhoArquivo) {
        List<String[]> registros = new ArrayList<>();
        try {
            List<String> linhas = Files.readAllLines(Paths.get(caminhoArquivo));
            for (int i = 1; i < linhas.size(); i++) {
                String linha = linhas.get(i);
                registros.add(linha.replace("\"","").split(","));
            }
        } catch (Exception e) {
            System.out.println("Erro ao ler CSV: " + e.getMessage());
        }
        return registros;
    }
}
