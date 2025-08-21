package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpcomingEvents extends JFrame implements ActionListener,ItemListener,MouseListener{
	JPanel panel;
	JButton confirm;
	JButton Back;
	JButton Exit;
	JLabel Area;
	JLabel icon;
	JLabel user;
	JComboBox combo;
	JLabel month;
	JLabel events;
	String list[]={"","January","February","March","April","May","June","July","August","September","October","November","December"};
	Connection connection;
	int reg;

	UpcomingEvents(int reg_no){
		reg=reg_no;
		panel=new JPanel(){
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				ImageIcon imageIcon = new ImageIcon("//Users//tanishullas//Desktop//project//Background.jpg");
				Image image = imageIcon.getImage();
				g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
			}
		};

		ImageIcon image=new ImageIcon("//Users//tanishullas//Desktop//project//icon.png");
		icon=new JLabel(image);
		user=new JLabel(String.valueOf(reg));
		Font font = new Font("Arial", Font.BOLD, 20);
		Font font1 = new Font("Arial", Font.BOLD, 15);

		Area=new JLabel();
		events=new JLabel();
		combo=new JComboBox(list);
		confirm=new JButton("Confirm");
		Back=new JButton("Back");
		Exit=new JButton("Exit");
		month=new JLabel("Select Month:");

		confirm.setBounds(440, 150, 100, 30);
		month.setBounds(70,100,200,30);
		combo.setBounds(210,102,330,30);
		Area.setBounds(150,250,200,200);
		Back.setBounds(0, 640, 80, 30);
		Exit.setBounds(520,640,80,30);
		icon.setBounds(440,10,50,50);
		user.setBounds(500,20,100,30);

		Back.setFont(font1);
		Exit.setFont(font1);
		user.setFont(font1);
		month.setFont(font1);
		events.setFont(font);

		Back.setOpaque(false);
		Back.setContentAreaFilled(false);
		Back.setBorderPainted(false);
		Exit.setOpaque(false);
		Exit.setContentAreaFilled(false);
		Exit.setBorderPainted(false);

		Back.addActionListener(this);
		Exit.addActionListener(this);
		confirm.addActionListener(this);
		combo.addItemListener(this);

		Back.addMouseListener(this);
		Exit.addMouseListener(this);
		confirm.addMouseListener(this);
		combo.addMouseListener(this);

		panel.add(Area);
		panel.add(events);
		panel.add(combo);
		panel.add(Back);
		panel.add(Exit);
		panel.add(icon);
		panel.add(user);
		panel.add(confirm);
		panel.add(month);
		panel.setLayout(null);

		connectToDatabase();
		add(panel);
		setSize(600,700);
		setLocationRelativeTo(null);
		setVisible(true);
		setTitle("Upcoming Events");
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

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==confirm){
			if(combo.getSelectedIndex()==1){
				display("January");
			}
			if(combo.getSelectedIndex()==2){
				display("February");
			}
			if(combo.getSelectedIndex()==3){
				display("March");
			}
			if(combo.getSelectedIndex()==4){
				display("April");
			}
			if(combo.getSelectedIndex()==5){
				display("May");
			}
			if(combo.getSelectedIndex()==6){
				display("June");
			}
			if(combo.getSelectedIndex()==7){
				display("July");
			}
			if(combo.getSelectedIndex()==8){
				display("August");
			}
			if(combo.getSelectedIndex()==9){
				display("September");
			}
			if(combo.getSelectedIndex()==10){
				display("October");
			}
			if(combo.getSelectedIndex()==11){
				display("November");
			}
			if(combo.getSelectedIndex()==12){
				display("December");
			}
		}
		if(e.getSource()==Back){
			openOption();
			dispose();
		}
		if(e.getSource()==Exit){
			System.exit(0);
		}
	}

	@Override public void itemStateChanged(ItemEvent e) {}

	void display(String months) {
		Area.setText("");
		try {
			int i=1;
			String newText=new String();
			String query = "select event from upcomingevents where month = ?";
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, months);
			ResultSet rs = statement.executeQuery();
			while (rs.next()) {
				String event = rs.getString("event");
				newText = "<html>"+Area.getText()+"<br><br>"+i+". "+event;
				events.setText("<html>Events in the month<br>of "+months+" are:");
				Area.setText(newText);
				i++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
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
		if(e.getSource()==confirm){
			confirm.setForeground(Color.LIGHT_GRAY);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		Back.setForeground(Color.BLACK);
		Exit.setForeground(Color.BLACK);
		confirm.setForeground(Color.BLACK);
	}
}


