package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ToDoList extends JFrame implements ActionListener,MouseListener{
	JButton display;
	JButton add;
	JPanel panel;
	JButton Back;
	JButton Exit;
	int reg;
	Connection connection;

	public ToDoList(int reg_no) {
		reg=reg_no;
		display = new JButton("Display Tasks");
		add = new JButton("Add Task");
		Back=new JButton("Back");
		Exit=new JButton("Exit");
		Font font = new Font("Arial", Font.BOLD, 15);

		panel = new JPanel(){
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				ImageIcon imageIcon = new ImageIcon("//Users//tanishullas//Desktop//project//Background.jpg");
				Image image = imageIcon.getImage();
				g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
			}
		};

		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

		display.addActionListener(this);
		add.addActionListener(this);
		Back.addActionListener(this);
		Exit.addActionListener(this);

		Back.addMouseListener(this);
		Exit.addMouseListener(this);
		display.addMouseListener(this);
		add.addMouseListener(this);

		Back.setFont(font);
		Back.setOpaque(false);
		Back.setContentAreaFilled(false);
		Back.setBorderPainted(false);

		Exit.setFont(font);
		Exit.setOpaque(false);
		Exit.setContentAreaFilled(false);
		Exit.setBorderPainted(false);

		JPanel mainPanel = new JPanel();
		JPanel mainPanel1 = new JPanel();
		mainPanel.setBackground(Color.DARK_GRAY);
		mainPanel1.setBackground(Color.LIGHT_GRAY);

		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(display, BorderLayout.EAST);
		mainPanel.add(add, BorderLayout.WEST);
		add(mainPanel, BorderLayout.NORTH);
		add(new JScrollPane(panel), BorderLayout.CENTER);

		mainPanel1.setLayout(new BorderLayout());
		mainPanel1.add(Exit, BorderLayout.EAST);
		mainPanel1.add(Back, BorderLayout.WEST);
		add(mainPanel1, BorderLayout.SOUTH);
		add(new JScrollPane(panel), BorderLayout.CENTER);

		connectToDatabase();
		setVisible(true);
		setTitle("To-Do List");
		setSize(600,700);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	void connectToDatabase() {
		String url = "jdbc:mysql://localhost:3306/project";
		String username = "root";
		String password = "Tarosh24";
		try {
			connection = DriverManager.getConnection(url, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	void displayTasks(int regNo) {
		panel.removeAll();
		try {
			String query = "SELECT task FROM todolist WHERE reg_no = ?";
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, regNo);
			ResultSet resultSet = statement.executeQuery();
			while (resultSet.next()) {
				String task = resultSet.getString("task");
				JCheckBox checkBox = new JCheckBox(task);
				checkBox.addActionListener(new RemoveTaskListener(task));
				panel.add(checkBox);
			}
			panel.revalidate();
			panel.repaint();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	void addTask(int regNo, String task) {
		try {
			String query = "INSERT INTO todolist (reg_no, task) VALUES (?, ?)";
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, regNo);
			statement.setString(2, task);
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	void removeTask(String task) {
		int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove this task?", "Confirm", JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION)
			try {
				String query = "DELETE FROM todolist WHERE task = ?";
				PreparedStatement statement = connection.prepareStatement(query);
				statement.setString(1, task);
				statement.executeUpdate();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==display){
			displayTasks(reg);
		}
		if(e.getSource()==add){
			String tasks = JOptionPane.showInputDialog("Enter task description:");
			addTask(reg, tasks);
			displayTasks(reg);
		}
		if(e.getSource()==Back){
			openOption();
			dispose();
		}
		if(e.getSource()==Exit){
			System.exit(0);
		}
	}

	class RemoveTaskListener implements ActionListener {
		private String task;
		public RemoveTaskListener(String task) {
			this.task = task;
		}
		public void actionPerformed(ActionEvent e) {
			removeTask(task);
			displayTasks(reg);
		}
	}

	void openOption(){
		new Option(reg);
	}

	@Override public void mouseClicked(MouseEvent e) {}
	@Override public void mousePressed(MouseEvent e) {}
	@Override public void mouseReleased(MouseEvent e) {}

	@Override
	public void mouseEntered(MouseEvent e) {
		if(e.getSource()==Back){
			Back.setForeground(Color.DARK_GRAY);
		}
		if(e.getSource()==Exit){
			Exit.setForeground(Color.DARK_GRAY);
		}
		if(e.getSource()==display){
			display.setForeground(Color.LIGHT_GRAY);
		}
		if(e.getSource()==add){
			add.setForeground(Color.LIGHT_GRAY);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		if(e.getSource()==Back){
			Back.setForeground(Color.BLACK);
		}
		if(e.getSource()==Exit){
			Exit.setForeground(Color.BLACK);
		}
		if(e.getSource()==display){
			display.setForeground(Color.BLACK);
		}
		if(e.getSource()==add){
			add.setForeground(Color.BLACK);
		}
	}
}


