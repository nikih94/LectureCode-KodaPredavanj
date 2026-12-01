package EN.P05;

import java.util.Random;

public class Maze {

    public boolean[][] maze;
    int m, n;

    public Maze(int m, int n){
        this.m = m; // rows
        this.n = n; // columns
        maze = new boolean[m][n];
    }

    public void createMaze(){
        Random r = new Random(4);
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(r.nextDouble() < 0.8) maze[i][j] = true;
            }
        }
    }

    public void printMaze(){
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (maze[i][j]) {
                    System.out.print("+");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    // x - columns ( n )
    // y - rows (m)
    public boolean pathExists(int x, int y, int endX, int endY){
        if(x < 0 || x >= n || y < 0 || y >= m) return false;
        if( !maze[y][x] ) return false;
        if( x== endX && y == endY ) return true;
        maze[y][x] = false; // mark as visited
        boolean res = pathExists(x+1,y, endX , endY) ||
                pathExists(x-1,y,endX,endY) ||
                pathExists(x, y-1,endX,endY) ||
                pathExists(x, y+1,endX,endY);
        maze[y][x] = true;
        return res;

    }

    static void main() {
        Maze m = new Maze(5,5);
        m.createMaze();
        m.printMaze();
        System.out.println("Path exists?: "+m.pathExists(0,0,4,4));
        System.out.println("Modify the maze");
        m.maze[3][3] = false;
        m.printMaze();
        System.out.println("Path exists?: "+m.pathExists(0,0,4,4));
        Maze m2 = new Maze(10,10);
        System.out.println("New maze");
        m2.createMaze();
        m2.printMaze();
        System.out.println("Path exists?: "+m2.pathExists(0,0,9,9));

    }


}
