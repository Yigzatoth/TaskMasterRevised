package GuiFormulario.Persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import GuiFormulario.Modelos.Activity;
import GuiFormulario.Modelos.Item;
import GuiFormulario.Modelos.Person;
import GuiFormulario.Modelos.Task;

public class DatabaseManager {

	private static final String URL = "jdbc:mysql://localhost:3306/taskmaster";
	private static final String USER = "root";
	private static final String PASSWORD = ""; // Coloca a tua password aqui

	private static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

	public static boolean gravarTaskNoSQL(Task task, int serial) {
		String sqlPerson = "INSERT INTO person (name, relation) VALUES (?, ?)";
		String sqlActivity = "INSERT INTO activity (activity_name, is_regular) VALUES (?, ?)";
		String sqlTask = "INSERT INTO task (serial_number, date, miscellaneous, duration, entry_type, person_id_person, activity_id_activity) VALUES (?, ?, ?, ?, ?, ?, ?)";
		String sqlTaskItem = "INSERT INTO task_item (task_serial_number, item_id_item) VALUES (?, ?)";

		try (Connection conn = getConnection()) {
			conn.setAutoCommit(false);

			try {
				int idPerson = -1;
				try (PreparedStatement psPerson = conn.prepareStatement(sqlPerson, Statement.RETURN_GENERATED_KEYS)) {
					psPerson.setString(1, task.getPerson().getName());
					psPerson.setString(2, task.getPerson().getRelation());
					psPerson.executeUpdate();
					try (ResultSet rs = psPerson.getGeneratedKeys()) {
						if (rs.next())
							idPerson = rs.getInt(1);
					}
				}

				int idActivity = -1;
				try (PreparedStatement psActivity = conn.prepareStatement(sqlActivity,
						Statement.RETURN_GENERATED_KEYS)) {
					psActivity.setString(1, task.getActivity().getActivityType());
					psActivity.setBoolean(2, task.getActivity().isRegular());
					psActivity.executeUpdate();
					try (ResultSet rs = psActivity.getGeneratedKeys()) {
						if (rs.next())
							idActivity = rs.getInt(1);
					}
				}

				try (PreparedStatement psTask = conn.prepareStatement(sqlTask)) {
					psTask.setInt(1, serial);
					psTask.setDate(2, new java.sql.Date(task.getDate().getTime()));
					psTask.setString(3, task.getMiscellaneous());
					psTask.setInt(4, task.getDuration());
					psTask.setString(5, task.getEntryType());
					psTask.setInt(6, idPerson);
					psTask.setInt(7, idActivity);
					psTask.executeUpdate();
				}

				try (PreparedStatement psTaskItem = conn.prepareStatement(sqlTaskItem)) {
					for (Item item : task.getItems()) {
						psTaskItem.setInt(1, serial);
						psTaskItem.setInt(2, item.getIdItem());
						psTaskItem.addBatch();
					}
					psTaskItem.executeBatch();
				}

				conn.commit();
				return true;
			} catch (SQLException e) {
				conn.rollback();
				e.printStackTrace();
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static Task carregarTaskDoSQL(int serial) {
		String sqlTask = "SELECT * FROM task WHERE serial_number = ?";
		String sqlPerson = "SELECT * FROM person WHERE id_person = ?";
		String sqlActivity = "SELECT * FROM activity WHERE id_activity = ?";
		String sqlItems = "SELECT ti.item_id_item, i.item_name FROM task_item ti JOIN item i ON ti.item_id_item = i.id_item WHERE ti.task_serial_number = ?";

		try (Connection conn = getConnection()) {
			try (PreparedStatement ps = conn.prepareStatement(sqlTask)) {
				ps.setInt(1, serial);
				ResultSet rs = ps.executeQuery();
				if (!rs.next())
					return null;

				Task task = new Task();
				task.setSerialNr(serial);
				task.setDate(rs.getDate("date"));
				task.setMiscellaneous(rs.getString("miscellaneous"));
				task.setDuration(rs.getInt("duration"));
				task.setEntryType(rs.getString("entry_type"));

				int idPerson = rs.getInt("person_id_person");
				int idActivity = rs.getInt("activity_id_activity");

				try (PreparedStatement psP = conn.prepareStatement(sqlPerson)) {
					psP.setInt(1, idPerson);
					ResultSet rsP = psP.executeQuery();
					if (rsP.next()) {
						Person p = new Person(rsP.getString("name"), rsP.getString("relation"));
						p.setIdPerson(idPerson);
						task.setPerson(p);
					}
				}

				try (PreparedStatement psA = conn.prepareStatement(sqlActivity)) {
					psA.setInt(1, idActivity);
					ResultSet rsA = psA.executeQuery();
					if (rsA.next()) {
						Activity a = new Activity(rsA.getString("activity_name"), rsA.getBoolean("is_regular"));
						a.setIdActivity(idActivity);
						task.setActivity(a);
					}
				}

				try (PreparedStatement psI = conn.prepareStatement(sqlItems)) {
					psI.setInt(1, serial);
					ResultSet rsI = psI.executeQuery();
					while (rsI.next()) {
						Item item = new Item(rsI.getInt("item_id_item"), rsI.getString("item_name"));
						task.addItem(item);
					}
				}
				return task;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public static boolean apagarDadosNoSQL(int serial) {
		String sql = "DELETE FROM task WHERE serial_number = ?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, serial);
			int rowsAffected = ps.executeUpdate();
			return rowsAffected > 0;
		} catch (SQLException e) {
			return false;
		}
	}

	public static boolean existeNoSQL(int serial) {
		String sql = "SELECT 1 FROM task WHERE serial_number = ?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, serial);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next(); // Retorna true se encontrar pelo menos uma linha
			}
		} catch (SQLException e) {
			return false;
		}
	}
}