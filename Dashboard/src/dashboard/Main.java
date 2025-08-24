package dashboard;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.fxml.FXMLLoader;

public class Main extends Application
{
	@Override
	public void start(Stage stage)
	{
		try
		{
			Parent root = FXMLLoader.load(getClass().getResource("views/main_scene.fxml"));
			Scene scene = new Scene(root, 1280, 720);
			stage.setTitle("Dashboard");
			stage.setScene(scene);
			stage.setResizable(true);
			
			scene.addEventFilter(KeyEvent.KEY_PRESSED, event ->
			{
				if(event.getCode() == KeyCode.F11)
				{
					stage.setFullScreen(true);
					event.consume();
				}
			});
			
			stage.show();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args)
	{
		launch(args);
	}
}
