package com.wisemind8h.calculator.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JPanel;

import com.wisemind8h.calculator.model.Memory;

@SuppressWarnings("serial")
public class Display extends JPanel{
	
	private final Screen  screen;
		
	public Display() {
		setBackground(new Color(46,49,50));
		screen = new Screen(Memory.getInstance().getActualText());
		add(screen, BorderLayout.NORTH);
		
		setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 25));
		
		//Keyboard keyboard = new Keyboard();
		//add(keyboard, BorderLayout.CENTER);
	}
}
