import java.util.*;
import java.util.stream.*;

public class AnaliseJogos {

    // Jogador com mais gols (normal, penalty, contra)
    public static String jogadorMaisGols(List<String[]> gols) {
        return jogadorMaisGolsTipo(gols, null);
    }

    public static String jogadorMaisPenalti(List<String[]> gols) {
        return jogadorMaisGolsTipo(gols, "Penalty");
    }

    public static String jogadorMaisContra(List<String[]> gols) {
        return jogadorMaisGolsTipo(gols, "Gol Contra");
    }

    private static String jogadorMaisGolsTipo(List<String[]> gols, String tipo) {
        return gols.parallelStream()
                .filter(linha -> linha.length > 3)
                // Limpa espaços e converte para maiúsculas
                .map(linha -> new String[]{linha[3].trim(), linha.length > 5 ? linha[5].trim() : ""})
                .filter(linha -> tipo == null || linha[1].equalsIgnoreCase(tipo))
                .map(linha -> linha[0])
                .filter(nome -> !nome.isEmpty())
                .collect(Collectors.groupingBy(j -> j, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + ")")
                .orElse("Nenhum");
    }

    // Jogador com mais cartões
    public static String jogadorMaisCartoes(List<String[]> cartoes, String tipoCartao) {
        return cartoes.parallelStream()
                .filter(linha -> linha.length > 4)
                .filter(linha -> tipoCartao.equalsIgnoreCase(linha[3].trim()))
                .map(linha -> linha[4].trim())
                .filter(nome -> !nome.isEmpty())
                .collect(Collectors.groupingBy(j -> j, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + ")")
                .orElse("Nenhum");
    }

    // Time com mais vitórias em determinado ano
    public static String timeMaisVitorias(List<String[]> partidas, int ano) {
        return partidas.parallelStream()
                .filter(linha -> linha.length > 10)
                .filter(linha -> {
                    try { return Integer.parseInt(linha[2].split("/")[2]) == ano; }
                    catch(Exception e) { return false; }
                })
                .map(linha -> linha[10].trim())
                .filter(v -> !v.equals("-") && !v.isEmpty())
                .collect(Collectors.groupingBy(t -> t, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + ")")
                .orElse("Nenhum");
    }

    // Estado com menos jogos
    public static String estadoMenosJogos(List<String[]> partidas, int anoInicio, int anoFim) {
        Map<String, Long> contagem = partidas.parallelStream()
                .filter(linha -> linha.length > 15)
                .filter(linha -> {
                    try {
                        int ano = Integer.parseInt(linha[2].split("/")[2]);
                        return ano >= anoInicio && ano <= anoFim;
                    } catch(Exception e) { return false; }
                })
                .flatMap(linha -> Stream.of(linha[14].trim(), linha[15].trim()))
                .filter(estado -> !estado.isEmpty())
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        return contagem.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + ")")
                .orElse("Nenhum");
    }

    // Partida com mais gols
    public static String placarMaisGols(List<String[]> partidas) {
        return partidas.parallelStream()
                .filter(linha -> linha.length > 13)
                .map(linha -> {
                    int mandante = parseIntSafe(linha[12]);
                    int visitante = parseIntSafe(linha[13]);
                    return new AbstractMap.SimpleEntry<>(
                            linha[4].trim() + " " + mandante + " x " + visitante + " " + linha[5].trim(),
                            mandante + visitante
                    );
                })
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + " gols)")
                .orElse("Nenhum");
    }

    // Estatísticas por time (coluna = índice da coluna numérica)
    public static String timeMaisPorColuna(List<String[]> estatisticas, int coluna) {
        return estatisticas.parallelStream()
                .filter(linha -> linha.length > coluna)
                .collect(Collectors.groupingBy(linha -> linha[2].trim(), Collectors.summingInt(linha -> parseIntSafe(linha[coluna]))))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + ")")
                .orElse("Nenhum");
    }

    public static String posseMedia(List<String[]> estatisticas, int coluna) {
        return estatisticas.parallelStream()
                .filter(linha -> linha.length > coluna)
                .collect(Collectors.groupingBy(linha -> linha[2].trim(), Collectors.averagingDouble(linha -> parseDoubleSafe(linha[coluna]))))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + String.format("%.2f", e.getValue()) + "%)")
                .orElse("Nenhum");
    }

    // Helpers seguros
    private static int parseIntSafe(String s) {
        try { return Integer.parseInt(s.trim()); } catch(Exception e) { return 0; }
    }

    private static double parseDoubleSafe(String s) {
        try { return Double.parseDouble(s.trim().replace("%","")); } catch(Exception e) { return 0; }
    }
}
