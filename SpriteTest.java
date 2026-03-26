package ypalacios22lab4;

import static org.junit.Assert.*;

import org.junit.Test;

import junit.framework.Assert;

public class SpriteTest {

	@Test
	public void testMove() {
		Sprite spt = new Sprite(0, 200, 0, 100);
		//starting x = 100
		//starting y = 50
		spt.setVelocity(100,100);
		//assertEquals()
		spt.move();
		assertEquals(200,spt.getX(),0.0);
	}
	
	@Test
	public void testIsCollided() {
		Sprite spt = new Sprite(0, 200, 0, 100);
		Sprite spt1 = new Sprite(0, 200, 0, 100);
		assertTrue(spt.isCollided(spt1));
	}

	@Test
	public void testIsOutOfBounds() {
		Sprite spt = new Sprite(200, 200, 100, 100);
		spt.setX(300);
		spt.setY(400);
		assertTrue(spt.isOutOfBounds());
		
	}

	@Test
	public void testUpdate() {
		Sprite spt = new Sprite(0, 200, 0, 100);
		spt.setVelocity(400,300);
		spt.update();
		assertEquals(200,spt.getX(),0.0);
		
		
	}

}
