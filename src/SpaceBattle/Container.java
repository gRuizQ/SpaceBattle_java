 package primeirojogo;

import javax.swing.JFrame;

import primeirojogo.Modelo.World;

public class Container extends JFrame{
	
	public Container() {
		add(new World());
;		setTitle("Viagem Estrelar");
		setSize(1024,728);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		this.setResizable(false);
		setVisible(true);
	}
	
	public static void main(String []args) {
		new Container();
	}
}
