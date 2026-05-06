package com.example.crud_produto;

import com.example.crud_produto.view.JavaFxApp;
import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class CrudProdutoApplication {

	public static ConfigurableApplicationContext context;

	public static void main(String[] args) {

		context = new SpringApplicationBuilder(CrudProdutoApplication.class)
				.headless(false).run(args);

		Application.launch(JavaFxApp.class, args);
	}
}