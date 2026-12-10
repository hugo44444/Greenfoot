import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class Explorer extends Actor
{
    private int turnSpeed = 4;
    private int moveSpeed = 2;

    public void act()
    {
        // Add your action code here.
        //When the player press the mouse button
        //the character should turn towards the mouse
       
        if(Greenfoot.mouseClicked(null)){
            //turn(turnSpeed);
            int mouseX = Greenfoot.getMouseInfo().getX();
            int mouseY = Greenfoot.getMouseInfo().getY();
            turnTowards(mouseX, mouseY);
            move(moveSpeed);
        }
       
       
        if(Greenfoot.isKeyDown("left")){
            turn(-turnSpeed);
        }
       
        if(Greenfoot.isKeyDown("right")){
            turn(turnSpeed);
        }
       
         if(Greenfoot.isKeyDown("up")){
            move(moveSpeed);
        }
       
        if(Greenfoot.isKeyDown("down")){
            move(-moveSpeed);
        }
       
       
    }
}