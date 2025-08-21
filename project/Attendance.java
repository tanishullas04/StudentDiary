package project;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.*;
import javax.swing.*;

public class Attendance extends JFrame implements ActionListener,ItemListener,MouseListener{
	JPanel panel;
	JLabel sub;
	JLabel att;
	JLabel tatt;
	JLabel per;
	JLabel attend;
	JLabel Option;
	JLabel classes;
	JLabel required;
	JLabel icon;
	JLabel user;
	JRadioButton Choice1;
	JRadioButton Choice2;
	JRadioButton Choice3;
	JRadioButton Choice4;
	JRadioButton Choice5;
	JComboBox combo;
	JButton confirm;
	JButton Back;
	JButton Exit;
	String list[]={"","Mathematics","Operating System","Computer Organization and Architecture","Formal Automata and Queing Theory","Professional Ethics","Program Paradigm"};
	int reg;
	double a = 0;
	double b = 0;
	double c = 0;
	ButtonGroup bg;
	DecimalFormat decimalFormat = new DecimalFormat("#.##");

	Attendance(int reg_no){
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
		combo=new JComboBox(list);
		per=new JLabel();
		att=new JLabel();
		tatt=new JLabel();
		attend=new JLabel("Current Attendance:");
		required=new JLabel();
		Option=new JLabel("<html>Select Desired<br>Attendance:");
		classes=new JLabel("No of Classes Required:");
		confirm=new JButton("Confirm");
		sub=new JLabel("Select subject:");
		Back=new JButton("Back");
		Exit=new JButton("Exit");

		Choice1=new JRadioButton("75%");
		Choice2=new JRadioButton("80%");
		Choice3=new JRadioButton("85%");
		Choice4=new JRadioButton("90%");
		Choice5=new JRadioButton("95%");
		bg=new ButtonGroup();

		Font font = new Font("Arial", Font.BOLD, 20);
		Font font1 = new Font("Arial", Font.BOLD, 15);

		attend.setBounds(100,200,200,30);
		att.setBounds(300,200,100,30);
		tatt.setBounds(340,200,100,30);
		per.setBounds(410,200,100,30);
		sub.setBounds(70,100,200,30);
		combo.setBounds(210,102,330,30);
		icon.setBounds(440,10,50,50);
		user.setBounds(500,20,100,30);
		confirm.setBounds(440, 150, 100, 30);
		Option.setBounds(100,275,200,50);
		classes.setBounds(275,400,250,30);
		Choice1.setBounds(125,350,100,30);
		Choice2.setBounds(125,450,100,30);
		Choice3.setBounds(125,500,100,30);
		Choice4.setBounds(125,500,100,30);
		Choice5.setBounds(125,550,100,30);
		required.setBounds(340,450,150,50);
		Back.setBounds(0, 640, 80, 30);
		Exit.setBounds(520,640,80,30);

		Back.setFont(font1);
		Exit.setFont(font1);
		Back.setOpaque(false);
		Back.setContentAreaFilled(false);
		Back.setBorderPainted(false);
		Exit.setOpaque(false);
		Exit.setContentAreaFilled(false);
		Exit.setBorderPainted(false);

		classes.setFont(font);
		Option.setFont(font);
		attend.setFont(font);
		att.setFont(font);
		tatt.setFont(font);
		per.setFont(font);
		required.setFont(font);
		Choice1.setFont(font);
		Choice2.setFont(font);
		Choice3.setFont(font);
		Choice4.setFont(font);
		Choice5.setFont(font);
		sub.setFont(font1);
		user.setFont(font1);

		bg.add(Choice1);
		bg.add(Choice2);
		bg.add(Choice3);
		bg.add(Choice4);
		bg.add(Choice5);

		confirm.addActionListener(this);
		combo.addItemListener(this);
		Choice1.addActionListener(this);
		Choice2.addActionListener(this);
		Choice3.addActionListener(this);
		Choice4.addActionListener(this);
		Choice5.addActionListener(this);
		Back.addActionListener(this);
		Exit.addActionListener(this);

		Back.addMouseListener(this);
		Exit.addMouseListener(this);
		confirm.addMouseListener(this);
		Choice1.addMouseListener(this);
		Choice2.addMouseListener(this);
		Choice3.addMouseListener(this);
		Choice4.addMouseListener(this);
		Choice5.addMouseListener(this);

		panel.add(Choice1);
		panel.add(Choice2);
		panel.add(Choice3);
		panel.add(Choice4);
		panel.add(Choice5);
		panel.add(Option);
		panel.add(classes);
		panel.add(required);
		panel.add(attend);
		panel.add(combo);
		panel.add(Back);
		panel.add(Exit);
		panel.add(icon);
		panel.add(user);
		panel.add(sub);
		panel.add(att);
		panel.add(tatt);
		panel.add(per);
		panel.add(confirm);
		panel.setLayout(null);

		add(panel);
		setSize(600,700);
		setLocationRelativeTo(null);
		setVisible(true);
		setTitle("Attendance");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==confirm){
			required.setText("");
			if(combo.getSelectedIndex()==1){
				getattendance("Math");
				gettoalattendance("Math");
				getPercent();
			}
			if(combo.getSelectedIndex()==2){
				getattendance("OS");
				gettoalattendance("OS");
				getPercent();
			}
			if(combo.getSelectedIndex()==3){
				getattendance("COA");
				gettoalattendance("COA");
				getPercent();
			}
			if(combo.getSelectedIndex()==4){
				getattendance("FLAT");
				gettoalattendance("FLAT");
				getPercent();
			}
			if(combo.getSelectedIndex()==5){
				getattendance("Ethics");
				gettoalattendance("Ethics");
				getPercent();
			}
			if(combo.getSelectedIndex()==6){
				getattendance("PP");
				gettoalattendance("PP");
				getPercent();
			}
		}

		if(e.getSource()==Back){
			openOption();
			dispose();
		}
		if(e.getSource()==Choice1){
			calculate((float) 0.75);
		}
		if(e.getSource()==Choice2){
			calculate((float) 0.80);
		}
		if(e.getSource()==Choice3){
			calculate((float) 0.85);
		}
		if(e.getSource()==Choice4){
			calculate((float) 0.90);
		}
		if(e.getSource()==Choice5){
			calculate((float) 0.95);
		}
		if(e.getSource()==Exit){
			System.exit(0);
		}
	}

	@Override public void itemStateChanged(ItemEvent e) {}

	void getattendance(String t){
		try{
			Class.forName("com.mysql.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","Tarosh24");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select "+t+" from Attendance where Reg_no="+reg);
			if (rs.next()) {
				a=rs.getDouble(1);
			}
			att.setText(Double.toString(a));
			con.close();
		}catch(Exception e){
			System.out.println(e);
		}
	}

	void gettoalattendance(String t){
		try{
			Class.forName("com.mysql.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","Tarosh24");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select classes from total where subject='"+t+"'");
			if (rs.next()) {
				b=rs.getDouble(1);
			}
			tatt.setText("/"+Double.toString(b)+" = ");
			con.close();
		}catch(Exception e){
			System.out.println(e);
		}
	}

	void getPercent(){
		c=((a/b)*100);
		String f = decimalFormat.format(c);
		if(c<75){
			per.setForeground(Color.RED);
		}else if(c<85){
			per.setForeground(Color.YELLOW);
		}else{
			per.setForeground(Color.GREEN);
		}
		per.setText(f+" %");
	}

	void calculate(float r){
		double d;
		if(c<r*100){
			d=((b*r)-a)/(-1-r);
			if(d-Math.floor(d)>0){
				d=Math.floor(d);
				d+=1;
			}
		}else{
			d=(a-(b*r))/r;
			d=Math.floor(d)*-1;
		}
		int i=(int)d;
		if(i==1)
			required.setText(String.valueOf(i)+" Class");
		else
			required.setText(String.valueOf(i)+" Classes");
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
		if(e.getSource()==Choice1){
			Choice1.setForeground(Color.DARK_GRAY);
		}
		if(e.getSource()==Choice2){
			Choice2.setForeground(Color.DARK_GRAY);
		}
		if(e.getSource()==Choice3){
			Choice3.setForeground(Color.DARK_GRAY);
		}
		if(e.getSource()==Choice4){
			Choice4.setForeground(Color.DARK_GRAY);
		}
		if(e.getSource()==Choice5){
			Choice5.setForeground(Color.DARK_GRAY);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		Back.setForeground(Color.BLACK);
		Exit.setForeground(Color.BLACK);
		confirm.setForeground(Color.BLACK);
		Choice1.setForeground(Color.BLACK);
		Choice2.setForeground(Color.BLACK);
		Choice3.setForeground(Color.BLACK);
		Choice4.setForeground(Color.BLACK);
		Choice5.setForeground(Color.BLACK);
	}
}


