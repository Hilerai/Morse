package morse;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;


public class Main extends Application {
    private final MorseTree tree = new MorseTree();
    private final TreeVisualizer visualizer = new TreeVisualizer(tree);

    @Override
    public void start(Stage primaryStage) {
        // Inserção
        TextField charField = new TextField();
        charField.setPromptText("Caractere (ex: A)");

        TextField morseField = new TextField();
        morseField.setPromptText("Código Morse (. e -)");

        Button insertBtn = new Button("Inserir");
        insertBtn.setOnAction(e -> {
            if (charField.getText().isEmpty() || morseField.getText().isEmpty()) {
                showAlert("Erro", "Preencha caractere e código Morse para inserir.");
                return;
            }
            char ch = Character.toUpperCase(charField.getText().charAt(0));
            boolean ok = tree.insert(ch, morseField.getText().trim());
            if (!ok) {
                showAlert("Erro", "Não foi possível inserir. Já existe símbolo nessa posição ou código inválido.");
            } else {
                visualizer.update();
            }
            charField.clear();
            morseField.clear();
        });

        // Codificar palavra
        TextField wordToEncode = new TextField();
        wordToEncode.setPromptText("Texto para codificar");
        TextField encodeResult = new TextField();
        encodeResult.setEditable(false);
        Button encodeBtn = new Button("Codificar");
        encodeBtn.setOnAction(e -> {
            if (tree.isEmpty()) {
                showAlert("Erro", "A árvore está vazia. Insira caracteres primeiro.");
                return;
            }
            String res = tree.encodeWord(wordToEncode.getText().trim());
            if (res == null) showAlert("Erro", "Algum caractere não existe na árvore.");
            else encodeResult.setText(res);
        });

        // Decodificar morse
        TextField morseToDecode = new TextField();
        morseToDecode.setPromptText("Morse para decodificar (letras por espaço)");
        TextField decodeResult = new TextField();
        decodeResult.setEditable(false);
        Button decodeBtn = new Button("Decodificar");
        decodeBtn.setOnAction(e -> {
            if (tree.isEmpty()) {
                showAlert("Erro", "A árvore está vazia. Insira caracteres primeiro.");
                return;
            }
            String res = tree.decodeWord(morseToDecode.getText().trim());
            if (res == null) showAlert("Erro", "Algum código Morse é inválido ou não existe na árvore.");
            else decodeResult.setText(res);
        });

        VBox controls = new VBox(8,
                new HBox(6, charField, morseField, insertBtn),
                new HBox(6, wordToEncode, encodeBtn, encodeResult),
                new HBox(6, morseToDecode, decodeBtn, decodeResult)
        );

        BorderPane root = new BorderPane();
        root.setTop(controls);
        root.setCenter(visualizer);

        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Árvore Binária - Código Morse");
        primaryStage.show();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



