package dashboard.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import dashboard.util.EnumScenes;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class MainController implements Initializable
{
	@FXML
	private VBox menu;
	@FXML
	private Pane mainPane;
	@FXML
	private Button kanban, financial, news, investment;
	
	@Override
	public void initialize(URL url, ResourceBundle resource)
	{
		
	}
	
	@FXML
	public void changeScene(ActionEvent event)
	{
		String id = ((Button)event.getSource()).getId();
		EnumScenes scene = EnumScenes.fromId(id);
		try
		{
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard/" + scene.getLocation()));
			Parent root = loader.load();
			this.mainPane.getChildren().setAll(root);
		}
		catch(IOException exception)
		{
			exception.printStackTrace();
		}
	}
}
