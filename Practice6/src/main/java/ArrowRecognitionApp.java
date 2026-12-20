import training.ArrowRecognizer;
import data.ArrowDataset;
import ui.ArrowRecognitionFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.nio.file.Path;

//java -cp target/classes ArrowRecognitionApp

/** Точка входа: загружает CSV и открывает приложение с управляемым обучением. */
public final class ArrowRecognitionApp {
    private ArrowRecognitionApp() { }

    public static void main(String[] args) throws Exception {
        Path dataDirectory = args.length > 0 ? Path.of(args[0]) : Path.of("data");
        ArrowDataset training = ArrowDataset.loadCsv(dataDirectory.resolve("arrows-train.csv"));
        ArrowDataset testing = ArrowDataset.loadCsv(dataDirectory.resolve("arrows-test.csv"));

        ArrowRecognizer recognizer = new ArrowRecognizer(20261124L);
        System.out.printf("Параметров сети: %d; примеров: train=%d, test=%d%n",
                recognizer.parameterCount(), training.size(), testing.size());

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { }
            new ArrowRecognitionFrame(recognizer, training, testing).setVisible(true);
        });
    }
}
