package SLO.P05;

import EN.P05.Maze;

import java.util.Random;

public class Labirint {

    boolean[][] maze;
    int m, n;

    public Labirint(int n, int m){
        this.n = n; // vrstice
        this.m = m; // kolone
        maze = new boolean[n][m]; // to je vse false
    }

    public void newMaze(){
        Random r = new Random(4);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
              if(r.nextDouble() < 0.8) maze[i][j] = true;
            }
        }
    }

    public void printMaze(){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(maze[i][j]) System.out.print("+"); // cesta
                else System.out.print(" "); // zid
            }
            System.out.println();
        }
    }

    public boolean pathExists(int x, int y, int endX, int endY){
        if(x< 0 || y < 0 || x >= m || y >= n) return false; // izven labirinta
        if(!maze[y][x]) return false; // celica je zid
        if( x == endX && y == endY) return true; // dosegli cilj!!
        maze[y][x] = false;
        boolean res = pathExists(x+1,y, endX , endY) ||
                pathExists(x, y +1, endX, endY) ||
                pathExists(x-1,y,endX,endY) ||
                pathExists(x, y-1,endX,endY);
        maze[y][x] = true;
        return res;
    }


    static void main(String[] args) {
        Labirint l = new Labirint(5,5);
        l.newMaze();
        l.printMaze();
        System.out.println("Obstaja pot?: "+l.pathExists(0,0,4,4));
        l.maze[3][3] = false;//zid
        l.printMaze();
        System.out.println("Obstaja pot?: "+l.pathExists(0,0,4,4));


    }
}
