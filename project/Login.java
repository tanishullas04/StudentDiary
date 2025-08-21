package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener, MouseListener {
	JPanel panel;
	JLabel logo;
	JLabel logo1;
	JLabel username;
	JLabel password;
	JLabel status;
	JLabel status1;
	JTextField user;
	JPasswordField pass;
	JButton submit;
	int reg;

	Login() {
		panel=new JPanel(){
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				ImageIcon imageIcon = new ImageIcon("//Users//tanishullas//Desktop//project//Background.jpg");
				Image image = imageIcon.getImage();
				g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
			}
		};

		ImageIcon image=new ImageIcon("//Users//tanishullas//Desktop//project//logo.png");
		ImageIcon image1=new ImageIcon("//Users//tanishullas//Desktop//project//logo1.png");

		logo=new JLabel(image);
		logo1=new JLabel(image1);
		username=new JLabel("REGISTER NO:");
		password=new JLabel("PASSWORD:");
		status= new JLabel();
		status1= new JLabel();
		user=new JTextField();
		pass=new JPasswordField();
		submit=new JButton("SUBMIT");

		Font font = new Font("Arial", Font.BOLD, 10);
		Font font1 = new Font("Arial",Font.BOLD, 20);

		logo.setBounds(150,70,300,225);
		logo1.setBounds(201,250,200,100);
		username.setBounds(150,460,200,30);
		password.setBounds(150,400,200,30);
		user.setBounds(300,400,150,30);
		pass.setBounds(300,460,150,30);
		submit.setBounds(225,550,150,40);
		status.setBounds(302, 380, 250, 20);
		status1.setBounds(302, 440, 250, 20);

		status.setForeground(Color.red);
		status1.setForeground(Color.red);
		status.setFont(font);
		status1.setFont(font);
		username.setFont(font1);
		password.setFont(font1);
		submit.setFont(font1);

		panel.add(username);
		panel.add(password);
		panel.add(user);
		panel.add(pass);
		panel.add(logo);
		panel.add(logo1);
		panel.add(submit);
		panel.add(status);
		panel.add(status1);
		panel.setLayout(null);

		submit.addActionListener(this);
		submit.addMouseListener(this);
		logo.addMouseListener(this);
		logo1.addMouseListener(this);

		add(panel);
		setSize(600,700);
		setLocationRelativeTo(null);
		setVisible(true);
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		try {
			int a[]=new int[20];
			String b[]=new String[20];
			int i=0,j=0;
			Class.forName("com.mysql.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","Tarosh24");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select Reg_no,password from student");
			while(rs.next()){
				a[i]=rs.getInt(1);
				b[i]=rs.getString(2);
				i++;
			}

			if(user.getText().isEmpty()&&pass.getText().isEmpty()){
				status.setText("Please enter username");
				status1.setText("Please enter password");
			}else if(user.getText().isEmpty()){
				status.setText("Please enter username");
				status1.setText("");
			}else if(pass.getText().isEmpty()){
				status.setText("");
				status1.setText("Please enter password");
			}else{
				boolean found=false;
				for (int t=0;t<i;t++){
					if(a[t]==Integer.valueOf(user.getText())){
						found=true;
						reg=Integer.valueOf(user.getText());
						j=t;
					}
				}
				if(found==true){
					if(b[j].equalsIgnoreCase(pass.getText())){
						openOption(reg);
						dispose();
					}else{
						status.setText("");
						status1.setText("");
						JOptionPane.showMessageDialog(this,"Invalid password. Please try again.","Invalid Password",JOptionPane.ERROR_MESSAGE);
					}
				}else{
					status.setText("Invalid username");
					status1.setText("");
				}
			}
			con.close();
		} catch(Exception f){
			System.out.println(f);
		}
	}

	void openOption(int reg) {
		new Option(reg);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if(e.getSource()==logo||e.getSource()==logo1){
			try {
				Desktop.getDesktop().browse(new URI("https://christuniversity.in/"));
			} catch (IOException | URISyntaxException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Override public void mousePressed(MouseEvent e) {}
	@Override public void mouseReleased(MouseEvent e) {}

	@Override
	public void mouseEntered(MouseEvent e) {
		if(e.getSource()==submit){
			submit.setForeground(Color.lightGray);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		if(e.getSource()==submit){
			submit.setForeground(Color.BLACK);
		}
	}
}


