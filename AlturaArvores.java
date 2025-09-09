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

public class AlturaArvores extends JFrame {

    public AlturaArvores(String titulo) {
        super(titulo);

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        File pasta = new File("src/Estatisticas/BUSCA");
        File[] arquivos = pasta.listFiles((dir, name) -> name.endsWith(".txt"));

        if (arquivos != null) {
            for (File arquivo : arquivos) {
                try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
                    String linha;
                    int tamanho = 0;
                    int alturaBST = 0;
                    int alturaAVL = 0;
                    String tipoBusca = "";

                    while ((linha = br.readLine()) != null) {
                        linha = linha.trim();
                        
                        if (linha.startsWith("Nome do tipo de busca:")) {
                            tipoBusca = linha.split(":")[1].trim();
                        } else if (linha.startsWith("Tamanho do conjunto de dados:")) {
                            tamanho = Integer.parseInt(linha.split(":")[1].trim());
                        } else if (linha.startsWith("Altura da BST: ")) {
                            alturaBST = Integer.parseInt(linha.split(":")[1].trim());
                        } else if (linha.startsWith("Altura da AVL: ")) {
                            alturaAVL = Integer.parseInt(linha.split(":")[1].trim());
                        }
                    }

                    if (tamanho > 0) {
                        if (alturaBST > 0) {
                            dataset.addValue(alturaBST, "BST", String.valueOf(tamanho));
                        }
                        if (alturaAVL > 0) {
                            dataset.addValue(alturaAVL, "AVL", String.valueOf(tamanho));
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "Altura BST vs AVL",
                "Número de elementos inseridos", 
                "Altura da árvore",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);
    }
}