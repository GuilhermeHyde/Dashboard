module Dashboard {
	requires javafx.controls;
	requires javafx.fxml;
	requires javafx.graphics;
	requires javafx.base;
	
	opens dashboard to javafx.graphics, javafx.fxml;
	opens dashboard.controller.kanban to javafx.fxml;
	opens dashboard.controller to javafx.fxml;
}
