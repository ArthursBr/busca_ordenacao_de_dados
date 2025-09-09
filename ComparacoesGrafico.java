import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ComparacoesGrafico extends JFrame {

    public ComparacoesGrafico(String titulo) {
        super(titulo);

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        File pasta = new File("src/Estatisticas/BUSCA"); // pasta onde estão os arquivos .txt de busca
        File[] arquivos = pasta.listFiles((dir, name) -> name.endsWith(".txt"));

        if (arquivos != null) {
            for (File arquivo : arquivos) {
                try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
                    String linha;
                    String busca = "";
                    int tamanho = 0;
                    int comparacoes = 0;

                    while ((linha = br.readLine()) != null) {
                        linha = linha.trim();
                        if (linha.startsWith("Nome do tipo de busca:")) {
                            busca = linha.split(":")[1].trim();
                        } else if (linha.startsWith("Tamanho do conjunto de dados:")) {
                            tamanho = Integer.parseInt(linha.split(":")[1].trim());
                        } else if (linha.startsWith("Número de comparações:")) {
                            comparacoes = Integer.parseInt(linha.split(":")[1].trim());

                            // DEBUG: ver se os dados estão sendo lidos
                            System.out.println(busca + " - " + tamanho + " - " + comparacoes);

                            // Adiciona no dataset
                            dataset.addValue(comparacoes, busca, String.valueOf(tamanho));
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        // Criar gráfico de barras
        JFreeChart chart = ChartFactory.createBarChart(
                "Número de Comparações vs Tamanho do Conjunto de Dados",
                "Tamanho do Conjunto de Dados",
                "Número de Comparações",
                dataset,
                PlotOrientation.VERTICAL,
                true,  // legenda
                true,  // tooltips
                false  // URLs
        );

        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);
    }

    // Para testar

}
