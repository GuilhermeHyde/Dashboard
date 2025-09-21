package dashboard.controller.kanban;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KanbanController implements Initializable
{
	@FXML
	private Button create;
	@FXML
	private FlowPane column_todo, column_doing, column_done;
	
	@Override
	public void initialize(URL url, ResourceBundle resource)
	{
		
	}
	
	@FXML
	public void create_postit()
	{
		Postit postit = new Postit();
		postit.setTitle("New Postit");
		postit.setDescription("description..");
		
		Node node = postit(postit);
		column_todo.getChildren().add(node);
	}
	
	private Node postit(Postit postit)
	{
		VBox node = new VBox();
		node.setPadding(new Insets(10));
		
		Label title = new Label(postit.getTitle());
		Button delete = new Button("remove");
		
		HBox card = new HBox(title, delete);
		card.setSpacing(40);
		card.setPadding(new Insets(10));
		
		delete.setOnAction(event -> {
			column_todo.getChildren().remove(node);
		});
		
		node.getChildren().addAll(card);
		node.setOnMouseClicked(event -> {
			try
			{
				FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard/views/postit_scene.fxml"));
				Parent root = loader.load();
				
				Stage stage = new Stage();
				stage.setTitle("Postit");
				stage.setScene(new Scene(root));
				stage.show();
			}
			catch(IOException exception)
			{
				exception.printStackTrace();
			}
		});
		return node;
	}
}
