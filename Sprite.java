package ypalacios22lab4;

import java.awt.Color;
import java.awt.Graphics;
/**
 * Lab 4 we will be creating a sprite and a constructor for the sprite, we will also
 * sets location,velocity,acceleration , and checks for things such as if the sprite is out of bounds,if it has collided,
 * as well as other things such as updating 
 * @Author Yairpalacios
 */
public class Sprite  {
double x; //x value
double y; //y value
double size; //size
double dx; //x velocity
double dy; //y velocity
Color myColor;
int minx; // min (x)
int miny; //min (y)

int maxx; // max (x)
int maxy; // max (y)
/**
 * COnstructor for the sprite, creating it with a 0 velocity, a black color, and centering the sprite
 */
public Sprite(int minx, int maxx,int miny, int maxy) {
	super();
	this.x = (minx+maxx)/2;
	this.y = (miny+maxy)/2;
	
	this.dx = 0;
	this.dy = 0;
	this.size = 10;
	this.myColor = Color.black;
	this.minx = minx;
	this.miny = miny;
	this.maxx = maxx;
	this.maxy = maxy;
}
/**
 * GETTERS AND SETTERS 
 */
public double getX() {
	return x;
}
public void setX(double x) {
	this.x = x;
}
public double getY() {
	return y;
}
public void setY(double y) {
	this.y = y;
}
public double getSize() {
	return size;
}
public void setSize(double size) {
	this.size = size;
}
public double getDx() {
	return dx;
}
public void setDx(double dx) {
	this.dx = dx;
}
public double getDy() {
	return dy;
}
public void setDy(double dy) {
	this.dy = dy;
}
public Color getMyColor() {
	return myColor;
}
public void setMyColor(Color myColor) {
	this.myColor = myColor;
}


public void setLocation(int nx, int ny) {
	this.x = nx;
	this.y = ny;
}

public void setVelocity(double ndx, double ndy) {
	this.dx = ndx;
	this.dy = ndy;
}

/**
 * Creates the oval for the class 
 */
public void drawOn(Graphics gfx) {
	gfx.setColor(myColor);
	gfx.fillOval((int)x, (int)y, (int)size, (int)size);
	gfx.drawOval((int)x, (int)y, (int)size, (int)size);
}

/**
 * Moves the position of the sprite by the velocity
 */

public void move() {
	this.x += dx;
	this.y += dy;
}

/**
 * updates sprite sprite velocity by multiplying factor
 */
public void accelerate(double factor) {
	this.dx *= factor;
	this.dy *= factor;
}

/**
 * Determines if the sprite is colided, we create a distance value that holds the squareroot
 * if the distance is not size and other size is more than distance, itll reutrn as true 
 * while else itll return false 
 */
public boolean isCollided(Sprite other) {
	double distance = Math.sqrt((other.x-this.x))+((other.y-this.y));
	if(distance<(this.size + other.size)) {
		return true;
	}else {
		return false;
	}
}

/**
 * Simply verifies if our x values are out of bounds by comparing it with the min and max values x,y, 
 */
public boolean isOutOfBounds() {
if(this.x > maxx || this.y > maxy || this.x < minx || this.y < miny) {
	return true;
}else {
	return false;
}
}
/**
 * The update method verifies if the sprite is out of bounds, if so it will fix the (x,y) value which is outside bounds back to the max(x,y) 
 * and then subtract the velocity this will rebound and update the location of the circles 
 */
public void update() {
	move();
	if(isOutOfBounds()==true) {
		if(x>maxx) {
			x=maxx;
			dx*=-1;
		}
		if(x<minx) {
			x=minx;
			dx*=-1;
		}
		if(y>maxy) {
			y=maxy;
			dy*=-1;
		}if(y<miny) {
			y=miny;
			dy*=-1;
		}
	}
}

}
