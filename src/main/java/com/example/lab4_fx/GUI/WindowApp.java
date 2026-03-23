package com.example.lab4_fx.GUI;

import com.example.lab4_fx.Core.DataProcessor;
import com.example.lab4_fx.Core.FileUtils;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

public class WindowApp extends Application {

    @Override
    public void start(Stage stage) {

        TextArea inputArea = new TextArea();
        inputArea.setPromptText("Введите числа по одному в строке");

        Button loadButton = new Button("Загрузить файл");
        Button processButton = new Button("Обработать");

        ListView<String> resultView = new ListView<>();

        loadButton.setOnAction(e -> {

            FileChooser chooser = new FileChooser();
            File file = chooser.showOpenDialog(stage);

            if (file != null) {

                List<String> lines = FileUtils.readLines(file.getAbsolutePath());

                inputArea.setText(String.join("\n", lines));
            }
        });

        processButton.setOnAction(e -> {

            String text = inputArea.getText();

            String[] lines = text.split("\\n");

            String[] result = DataProcessor.processPipeline(lines);

            resultView.setItems(
                    FXCollections.observableArrayList(result)
            );
        });

        VBox root = new VBox(10,
                new Label("Входные данные"),
                inputArea,
                loadButton,
                processButton,
                new Label("Результат"),
                resultView
        );

        root.setPrefSize(400, 500);

        stage.setTitle("Обработка данных");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}