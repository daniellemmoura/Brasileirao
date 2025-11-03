import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String[]> gols = CSVUtil.lerCSV("data/campeonato-brasileiro-gols.csv");
        List<String[]> cartoes = CSVUtil.lerCSV("data/campeonato-brasileiro-cartoes.csv");
        List<String[]> partidas = CSVUtil.lerCSV("data/campeonato-brasileiro-full.csv");
        List<String[]> estatisticas = CSVUtil.lerCSV("data/campeonato-brasileiro-estatisticas-full.csv");

        System.out.println("=== Jogadores ===");
        System.out.println("Mais gols: " + AnaliseJogos.jogadorMaisGols(gols));
        System.out.println("Mais gols de pênalti: " + AnaliseJogos.jogadorMaisPenalti(gols));
        System.out.println("Mais gols contra: " + AnaliseJogos.jogadorMaisContra(gols));
        System.out.println("Mais cartões amarelos: " + AnaliseJogos.jogadorMaisCartoes(cartoes,"Amarelo"));
        System.out.println("Mais cartões vermelhos: " + AnaliseJogos.jogadorMaisCartoes(cartoes,"Vermelho"));

        System.out.println("\n=== Times/Partidas ===");
        System.out.println("Mais vitórias em 2008: " + AnaliseJogos.timeMaisVitorias(partidas, 2008));
        System.out.println("Estado com menos jogos: " + AnaliseJogos.estadoMenosJogos(partidas,2003,2022));
        System.out.println("Partida com mais gols: " + AnaliseJogos.placarMaisGols(partidas));
    }
}
