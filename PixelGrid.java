import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Container;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.util.Arrays;

public class PixelGrid {
  int ROWS;
  int COLS;
  int D;
  
  private PixelGridPanel panel;
  private JFrame frame;

  public PixelGrid(int rows, int cols, int d){
    ROWS = rows;
    COLS = cols;
    D = d;
    setupWindow();
  }
  
  public void update(boolean[][] grid){
    panel.update(grid);
  }
  
  private void setupWindow(){
    frame = new JFrame();
    Container c = frame.getContentPane();
    
    frame.setTitle("PixelGrid");
    //              x  y  width      height
    frame.setBounds(0, 0, ROWS * D, COLS * D);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.setVisible(true);
    
    panel = new PixelGridPanel(ROWS * D, COLS * D, D);
    c.add(panel);
  }
  
}

class PixelGridPanel extends JPanel{
    private int width;
    private int height;
    private int d;
    private boolean[][] grid;

    public PixelGridPanel(int width, int height, int d) {
        this.width = width;
        this.height = height;
        this.d = d;
        setBorder(BorderFactory.createLineBorder(Color.black));
    }

    public Dimension getPreferredSize() {
        return new Dimension(width,height);
    }

    public void update(boolean[][] grid){
      this.grid = grid;
      repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);       
        g.setColor(Color.BLACK);
        drawGrid(g, this.grid);
    }
    
    private void drawGrid(Graphics g, boolean[][] grid){    
      for(int row = 0; row < grid.length; row++){
        for(int col = 0; col < grid[0].length; col++){
          if(grid[row][col]){
            g.fillRect(d * row, d * col, d, d);
          }
        }
      }
    }
}