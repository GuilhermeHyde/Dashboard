package dashboard.util;

public enum EnumScenes
{
	KANBAN("views/kanban_scene.fxml", "kanban"),
	FINANCIAL("views/financial_scene.fxml", "financial"),
	NEWS("views/news_scene.fxml", "news"),
	INVESTMENT("views/investment_scene.fxml", "investment");
	
	private String location, id;
	
	EnumScenes(String location, String id)
	{
		this.location = location;
		this.id = id;
	}
	
	public String getLocation()
	{
		return this.location;
	}
	
	public String getId()
	{
		return this.id;
	}
	
	public static EnumScenes fromId(String id)
	{
		for(EnumScenes scene : values())
		{
			if(scene.getId().equals(id)) return scene;
		}
		throw new IllegalArgumentException(id + " is not exist...");
	}
}
