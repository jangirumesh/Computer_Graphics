import java.awt.*;
import javax.swing.*;

class line extends JPanel{
   protected void paintComponent(Graphics g)
   {
    super.paintComponent(g);
    drawline(g,50,50,200,300);
   }

   void drawline(Graphics g, int x1, int y1, int x2 , int y2)
   {
     int dx = x2 - x1;
     int dy = y2 - y1;

     int steps = Math.max(Math.abs(dx), Math.abs(dy));

     float xincrement = dx/(float)steps;
     float yincrement = dy/(float)steps;

     float x = x1;
     float y = y1;
    
        g.setColor(Color.pink);
     for(int i=0;i<=steps;i++)
     {
        g.fillRect(Math.round(x), Math.round(y), 2, 2);
        x += xincrement;
        y += yincrement;
     }
   }
}


class Ddaline {
    public static void main(String arg[])
    {
        JFrame frame  = new JFrame("DDA_Line");
        frame.setSize(600,600);
        line l = new line();
        frame.add(l);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
