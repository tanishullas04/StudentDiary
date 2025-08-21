package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Option extends JFrame implements ActionListener,MouseListener{
	JPanel panel;
	JLabel Option1;
	JLabel Option2;
	JLabel Option3;
	JLabel icon;
	JLabel user;
	JRadioButton Choice1;
	JRadioButton Choice2;
	JRadioButton Choice3;
	JButton Back;
	ButtonGroup bg;
	int reg;

	Option(int reg_no){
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
		Option1=new JLabel("Attendance");
		Option2=new JLabel("To-do List");
		Option3=new JLabel("Upcoming events");
		Choice1=new JRadioButton();
		Choice2=new JRadioButton();
		Choice3=new JRadioButton();
		Back=new JButton("Back");
		bg=new ButtonGroup();

		Font font = new Font("Arial", Font.BOLD, 20);
		Font font1 = new Font("Arial", Font.BOLD, 15);

		icon.setBounds(440,10,50,50);
		user.setBounds(500,20,100,30);
		Option1.setBounds(170, 150, 200,30);
		Option2.setBounds(170, 300, 200,30);
		Option3.setBounds(170, 450, 200,30);
		Choice1.setBounds(370, 150, 100,30);
		Choice2.setBounds(370, 300, 100,30);
		Choice3.setBounds(370, 450, 100,30);
		Back.setBounds(0, 640, 80, 30);

		Back.setFont(font1);
		Back.setOpaque(false);
		Back.setContentAreaFilled(false);
		Back.setBorderPainted(false);

		Option1.setFont(font);
		Option2.setFont(font);
		Option3.setFont(font);
		user.setFont(font1);

		bg.add(Choice1);
		bg.add(Choice2);
		bg.add(Choice3);

		panel.add(Option1);
		panel.add(Option2);
		panel.add(Option3);
		panel.add(Choice1);
		panel.add(Choice2);
		panel.add(Choice3);
		panel.add(icon);
		panel.add(user);
		panel.add(Back);
		panel.setLayout(null);

		Choice1.addActionListener(this);
		Choice2.addActionListener(this);
		Choice3.addActionListener(this);
		Back.addActionListener(this);
		Back.addMouseListener(this);

		add(panel);
		setSize(600,700);
		setLocationRelativeTo(null);
		setVisible(true);
		setTitle("Option");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==Choice1){
			openAttendance();
			dispose();
		}else if(e.getSource()==Choice2){
			openToDoList();
			dispose();
		}else if(e.getSource()==Choice3){
			openUpcomingEvents();
			dispose();
		}else if(e.getSource()==Back){
			openLogin();
			dispose();
		}
	}

	void openAttendance(){
		new Attendance(reg);
	}

	void openToDoList(){
		new ToDoList(reg);
	}

	void openUpcomingEvents(){
		new UpcomingEvents(reg);
	}

	void openLogin(){
		new Login();
	}

	@Override public void mouseClicked(MouseEvent e) {}
	@Override public void mousePressed(MouseEvent e) {}
	@Override public void mouseReleased(MouseEvent e) {}

	@Override
	public void mouseEntered(MouseEvent e) {
		if(e.getSource()==Back){
			Back.setForeground(Color.DARK_GRAY);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		Back.setForeground(Color.BLACK);
	}
}


