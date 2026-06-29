package GuiFormulario.Modelos;

import java.io.Serializable;

public class Activity implements Serializable {
	private static final long serialVersionUID = 1L;

	private int idActivity;
	private String activityType;
	private boolean isRegular;

	public Activity(String activityType, boolean isRegular) {
		this.activityType = activityType;
		this.isRegular = isRegular;
	}

	public int getIdActivity() {
		return idActivity;
	}

	public void setIdActivity(int idActivity) {
		this.idActivity = idActivity;
	}

	public String getActivityType() {
		return activityType;
	}

	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}

	public boolean isRegular() {
		return isRegular;
	}

	public void setRegular(boolean isRegular) {
		this.isRegular = isRegular;
	}
}