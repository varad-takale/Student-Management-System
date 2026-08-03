import java.awt.Button;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;




public class Regi implements ActionListener{
Label L1,L2,L3,L4;
JLabel L5;
TextField tf1,tf2,tf3;
Button b1,b2;
Frame f1;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
   Regi obj=new Regi ();
	}
	Regi(){
		f1=new Frame();
		f1.setSize(800,275);
		f1.setLayout(null);
		//f1.setResizable(false);
		
		
		L1=new Label("Registration Form");
		L1.setBounds(275,60,250,25);
		L1.setFont(new Font("Arial",Font.BOLD,22));
		f1.add(L1);
		
		
		L2=new Label("userId");
		L2.setBounds(400,100,80,25);
		
		f1.add(L2);
		
		tf1=new TextField();
		tf1.setBounds(495,100,250,25);
		f1.add(tf1);
		
		L3=new Label("name");
		L3.setBounds(400,140,80,25);
		
		f1.add(L3);
		
		tf2=new TextField();
		tf2.setBounds(495,140,250,25);
		f1.add(tf2);
		
		L4=new Label("password");
		L4.setBounds(400,180,80,25);
		
		f1.add(L4);
		
		tf3=new TextField();
		tf3.setBounds(495,180,250,25);
		f1.add(tf3);
		
		b1=new Button("submit");
		b1.setBounds(400,220,100,30);
		f1.add(b1);
		
		b2=new Button("cancel");
		b2.setBounds(520,220,100,30);
		f1.add(b2);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		
		L5=new JLabel();
		L5.setBounds(15,100,365,150);
		L5.setIcon(new ImageIcon("C:\\abc\\one.jpg"));
		f1.add(L5);
		f1.setVisible(true);
		
		tf2.addKeyListener(new KeyAdapter()
		{
			public void keyTyped(KeyEvent ke)
			{
				char ch=ke.getKeyChar();
			if(!((ch>='a'&& ch<='z')||(ch>='A' && ch<='Z')||ch==KeyEvent.VK_BACK_SPACE))
			{
				f1.getToolkit().beep();
				ke.consume();
			}
			}
		});
		
		tf1.addKeyListener(new KeyAdapter()
		{
			public void keyTyped(KeyEvent ke)
			{
				char ch=ke.getKeyChar();
			if(!((ch>='0' && ch<='9')||ch==KeyEvent.VK_BACK_SPACE))
			{
				f1.getToolkit().beep();
				ke.consume();
			}
			else 
				if(tf3.getText().length()==10)
				{
					if(ch==KeyEvent.VK_BACK_SPACE)
					f1.getToolkit().beep();
					tf3.setText(tf3.getText().substring(0,tf3.getText().length()-1));
					ke.consume();
				}
			}
		});

	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		Object ob=e.getSource();
		if(ob==b2)
		f1.dispose();
		
	}

}
