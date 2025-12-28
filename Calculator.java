import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

class c implements ActionListener{
	JFrame f;
	JTextField t1;
	JPanel p;
	JButton b;
	String op="=";
	int res=0;
	boolean flag=true;
	c(){
		f=new JFrame("My Calculator");
		f.setLayout(new BorderLayout());
		f.setSize(800, 800);
		t1=new JTextField("0");
		t1.setEditable(false);
		p=new JPanel();
		p.setLayout(new GridLayout(4,4));
		String s="123+456-789*0/%=";
		for(int i=0;i<s.length();i++)
		{
			b=new JButton(s.substring(i, i+1));
			b.addActionListener(this);
			p.add(b);
		}
		f.add(t1,BorderLayout.NORTH);
		f.add(p);
		f.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
		String s=e.getActionCommand();
		if(s.charAt(0)>='0'&&s.charAt(0)<='9')
		{
			if(flag)
				t1.setText(s);
			else
				t1.setText(t1.getText()+s);
			flag=false;
		}
		else
		{
			cal(Integer.parseInt(t1.getText()));
			op=s;
			flag=true;
		}
	}
	public void cal(int n) {
		if(op.equals("+"))
			res+=n;
		else if(op.equals("-"))
			res-=n;
		else if(op.equals("*"))
			res*=n;
		else if(op.equals("/"))
			res/=n;
		else if(op.equals("%"))
			res%=n;
		else
			res=n;
		t1.setText(""+res);
	}
	
}
public class Calculator {
	public static void main(String args[])
	{
		new c();
	}
}