// super simple Conway's Game of Life

public class LifeGame {
    private static final int ROWS = 100;
    private static final int COLS = 100;
    
    private static final int RIGHT_EDGE = COLS - 1;
    private static final int BOTTOM_EDGE = ROWS - 1;
    
    private static final int GENERATIONS = 1000;

    public static void main(String[] args){
      PixelGrid pg = new PixelGrid(ROWS, COLS, 5);
    
      boolean[][] grid = new boolean[ROWS][COLS];
      
      // initial setup - the "R-pentomino"
      grid[49][50] = true;
      grid[50][50] = true;
      grid[50][51] = true;
      grid[51][50] = true;
      grid[51][49] = true;
      
      for(int n = 0; n < GENERATIONS; n++){
          pg.update(grid);
          
          boolean[][] newGrid = new boolean[ROWS][COLS];
      
          for(int row = 0; row < ROWS; row++){
              for(int col = 0; col < COLS; col++){
                // for each cell
                // count neighbors
                int neighbors = 0;
                //  NW N NE
                //  W  C E
                //  SW S SE
                
                // NW
                if(row > 0 && col > 0 && grid[row - 1][col - 1]) neighbors++;
                // N
                if(row > 0 && grid[row - 1][col]) neighbors++;
                // NE
                if(row > 0 && col < RIGHT_EDGE && grid[row - 1][col + 1]) neighbors++;
                // E
                if(col < RIGHT_EDGE && grid[row][col + 1]) neighbors++;
                // SE
                if(row < BOTTOM_EDGE && col < RIGHT_EDGE && grid[row + 1][col + 1]) neighbors++;
                // S
                if(row < BOTTOM_EDGE && grid[row + 1][col]) neighbors++;
                // SW
                if(row < BOTTOM_EDGE && col > 0 && grid[row + 1][col - 1]) neighbors++;
                // W
                if(col > 0 && grid[row][col - 1]) neighbors++;
                
                //Any live cell with fewer than two live neighbours dies, as if by underpopulation.
                //Any live cell with two or three live neighbours lives on to the next generation.
                //Any live cell with more than three live neighbours dies, as if by overpopulation.
                //Any dead cell with exactly three live neighbours becomes a live cell, as if by reproduction.
                
                // TODO set grid spaces in newGrid according to the rules above

                if(neighbors == 2 && grid[row][col]) newGrid[row][col] = true;
                else if(neighbors == 3) newGrid[row][col] = true;
              }
          }
          // replace the old grid
          grid = newGrid;
          
          try {
            Thread.sleep(50); // wait 500 ms for next frame
          } catch (InterruptedException e){
            
          }  
      }
  }
}