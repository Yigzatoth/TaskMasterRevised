package GuiFormulario.Modelos;

import java.io.Serializable;

public class Item implements Serializable {
	private static final long serialVersionUID = 1L;

	// Constantes para mapeamento fixo dos IDs da base de dados
	public static final int ID_WATER = 1;
	public static final int ID_FOOD = 2;
	public static final int ID_TICKETS = 3;
	public static final int ID_ID = 4;

	private int idItem;
	private String itemName;

	public Item(int idItem, String itemName) {
		this.idItem = idItem;
		this.itemName = itemName;
	}

	public int getIdItem() {
		return idItem;
	}

	public void setIdItem(int idItem) {
		this.idItem = idItem;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
}