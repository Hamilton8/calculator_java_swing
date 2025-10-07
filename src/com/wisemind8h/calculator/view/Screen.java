package com.wisemind8h.calculator.view;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;

@SuppressWarnings("serial")
public class Screen extends JLabel{
	
	public Screen() {
		
	}
	
	public Screen(String text) {
		super(text);
		setForeground(Color.WHITE);
		setFont(new Font("courier",Font.PLAIN, 20));
		 
	}
}
