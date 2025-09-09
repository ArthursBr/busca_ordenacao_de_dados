import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TempoOrdenacaoGraficoColuna extends JFrame {

    public TempoOrdenacaoGraficoColuna(String titulo) {
        super(titulo);

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        File pasta = new File("src/Estatisticas/ORDENACAO");
        File[] arquivos = pasta.listFiles((dir, name) -> name.endsWith(".txt"));

        if (arquivos != null) {
            for (File arquivo : arquivos) {
                try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
                    String linha;
                    String algoritmo = "";
                    int tamanho = 0;
                    long tempo = 0;

                    while ((linha = br.readLine()) != null) {
                        if (linha.startsWith("Nome do algoritmo:")) {
                            algoritmo = linha.split(":")[1].trim();
                        } else if (linha.startsWith("Tamanho do conjunto de dados:")) {
                            tamanho = Integer.parseInt(linha.split(":")[1].trim());
                        } else if (linha.startsWith("Tempo de ordenacao (ms):")) {
                            tempo = Long.parseLong(linha.split(":")[1].trim());
                            if (tempo == 0) tempo = 1; // evita zero
                            dataset.addValue((double) tempo, algoritmo, String.valueOf(tamanho));
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        // Criar gráfico de colunas
        JFreeChart chart = ChartFactory.createBarChart(
                "Tempo de Ordenação vs Tamanho do Conjunto de Dados",
                "Tamanho do Conjunto de Dados",
                "Tempo de Ordenação (ms)",
                dataset
        );

        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);
    }


}
