package com.example.crud_produto.view;

import com.example.crud_produto.CrudProdutoApplication;
import com.example.crud_produto.entity.Produto;
import com.example.crud_produto.service.ProdutoService;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.*;

public class JavaFxApp extends Application {

    public void start(Stage stage){

        ProdutoService service = CrudProdutoApplication.
                context.getBean(ProdutoService.class);

        TextField nome = new TextField();
        nome.setText("Nome");

        TextField preco = new TextField();
        preco.setText("Preço");

        Button salvar = new Button("Salvar");

        salvar.setOnAction(e -> {

            Produto produto = new Produto();
            produto.setNome(nome.getText());
            produto.setPreco(Double.parseDouble(preco.getText()));

            service.salvar(produto);

            nome.clear();
            preco.clear();

            System.out.println("Produto salvo!");
        });

        VBox root = new VBox();
        root.getChildren().addAll(nome, preco, salvar);
        stage.setScene(new Scene(root, 300, 300));
        stage.setTitle("Cadastro de produtos.");
        stage.show();
    }
}
