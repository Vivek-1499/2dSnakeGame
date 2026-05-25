package snakegame;

import java.awt.Color;

import javax.swing.JFrame;

public class Main {

	public static void main(String[] args) {
		JFrame f = new JFrame();
		Gameplay gameplay = new Gameplay();
		f.add(gameplay);
		f.setTitle("Snake Game");
		f.setBounds(10, 10, 905, 700); // left, right, width, height
		f.setResizable(false);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setBackground(Color.DARK_GRAY);
		f.setVisible(true);
		
		
	}

}
