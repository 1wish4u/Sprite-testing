package ypalacios22lab4;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

import javax.swing.JFrame;

/**
 * In the sprite frame class, we extend JFrame to make the frame, then implement ActionListener 
 * We create the spriteFrame, implement our sprites in an array, painting  with graphics 
 * @Author Yairpalacios  
 */
public class SpriteFrame extends JFrame implements ActionListener{
	
	//timer variable to be initialized later
	Timer timer;
	Sprite spriteList[];
	
	
	private static final int DELAY = 1000/15;  // timer delay 
	
	public static final int WINDOW_WIDTH = 700, WINDOW_HEIGHT = 500; //Window width, and window height initialized 
	//private MainPanel myPanel;
	
	/**
	 * Constructor for the sprites array, Jframe, and the timer 
	 * 
	 */
	public SpriteFrame () {
		super("Frame");
		//creating and initializing frame 
		this.setSize(WINDOW_WIDTH,WINDOW_HEIGHT);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
		//make this frame visible
		this.setVisible(true);
		
	

		//initializes the sprite array
		this.spriteList = new Sprite[10];
		for(int i=0;i<spriteList.length;i++){
			Sprite newSprite = new Sprite(0,WINDOW_WIDTH,0,WINDOW_HEIGHT);
				newSprite.setDx(Math.random()*20);
				newSprite.setDy(Math.random()*15);
				spriteList[i] = newSprite;
			}
		
		//start timer
		//creating timer with delay and this
		this.timer = new Timer(DELAY,this);
		timer.start();
		}
		

	/**
	 * Paint method simply creates a white background for the JFrame 
	 * the for loop is to draw the sprites in the sprite list
	 */
	public void paint(Graphics gfx){
		gfx.setColor(Color.white);
		gfx.fillRect(0,0, WINDOW_WIDTH, WINDOW_HEIGHT);
		
		for(int i = 0;i <spriteList.length;i++) {
			spriteList[i].drawOn(gfx);
		}
		
		
	
	}

	/**
	 * actionPerformed simply updates the spriteList array with a nested for loop and checks for colisions,
	 * and handles these colisions by reversing the direction if collision is detected between the I and J 
	 * then, it triggers a repaint of the component to reflect the updated sprite positions.
	 */
	
	@Override
	public void actionPerformed(ActionEvent e) {
		for (int i = 0;i < spriteList.length;i++) {
			spriteList[i].update();
			for(int j =i+1;j<spriteList.length;j++) {
				if(spriteList[i].isCollided(spriteList[j])) {
					spriteList[i].setDx(spriteList[i].getDx()*-1);
					spriteList[i].setDy(spriteList[i].getDy()*-1);
				}
			}
		}

		this.repaint();
	}
}
