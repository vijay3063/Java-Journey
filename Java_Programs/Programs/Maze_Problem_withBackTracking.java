import java.util.ArrayList;
import java.util.Arrays;

public class Maze_Problem_withBackTracking {
    public static void main(String[] args) {
        // int ans = count(3, 4);
        // System.out.println(ans);

        // ArrayList<String> list = pathRet("", 3, 4);
        // System.out.println(list);

        // path("", 3, 4);
        // System.out.println(pathRetDiagonal("", 3, 3));

        boolean[][] board = {
                { true, true, true },
                { true, true, true },
                { true, true, true }
        };
        int[][] path = new int[board.length][board[0].length];
        PathPrint("", board, 0, 0, path, 1);
    }

    static int count(int r, int c) {
        if (r == 1 || c == 1) {
            return 1;
        }

        int left = count(r - 1, c);
        int right = count(r, c - 1);

        return left + right;
    }

    static void path(String p, int r, int c) {
        if (r == 1 && c == 1) {
            System.out.println(p);
            return;
        }

        if (r > 1) {
            path(p + 'D', r - 1, c);
        }

        if (c > 1) {
            path(p + 'R', r, c - 1);
        }
    }

    static ArrayList<String> pathRet(String p, int r, int c) {
        if (r == 1 && c == 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        // if(r != 1 && c != 1){
        // ArrayList<String> right = pathRet( p + 'D', r - 1, c);
        // ArrayList<String> left = pathRet( p + 'R', r, c - 1); <-- chnages are made
        // over here -->
        // left.addAll(right);
        // ans.addAll(left);
        // }
        if (c > 1) {
            // ArrayList<String> left = pathRet( p + 'R', r, c - 1); <-- chnages are made
            // over here -->
            ans.addAll(pathRet(p + 'R', r, c - 1));
        }
        if (r > 1) {
            // ArrayList<String> right = pathRet( p + 'D', r - 1, c); <-- chnages are made
            // over here -->
            ans.addAll(pathRet(p + 'D', r - 1, c));
        }

        return ans;
    }

    static ArrayList<String> pathRetDiagonal(String p, int r, int c) {
        if (r == 1 && c == 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if (r > 1 && c > 1) {
            ans.addAll(pathRetDiagonal(p + 'D', r - 1, c - 1));
        }
        if (c > 1) {
            ans.addAll(pathRetDiagonal(p + 'H', r, c - 1));
        }
        if (r > 1) {
            ans.addAll(pathRetDiagonal(p + 'V', r - 1, c));
        }

        return ans;
    }

    static void PathRestrictions(String p, boolean[][] maze, int r, int c) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(p);
            return;
        }
        if (!maze[r][c]) {
            return;
        }

        if (r < maze.length - 1) {
            PathRestrictions(p + 'D', maze, r + 1, c);
        }

        if (c < maze[0].length - 1) {
            PathRestrictions(p + 'R', maze, r, c + 1);
        }
    }

    static void PathWithoutRestriction(String p, boolean[][] maze, int r, int c) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(p);
            return;
        }
        if (!maze[r][c]) {
            return;
        }

        // I am considering this block in my path
        maze[r][c] = false;
        if (r < maze.length - 1) {
            PathWithoutRestriction(p + 'D', maze, r + 1, c);
        }

        if (c < maze[0].length - 1) {
            PathWithoutRestriction(p + 'R', maze, r, c + 1);
        }

        if (r > 0) {
            PathWithoutRestriction(p + 'U', maze, r - 1, c);
        }

        if (c > 0) {
            PathWithoutRestriction(p + 'L', maze, r, c - 1);
        }

        //this line is where the funtion will be over
        // so before the function gets removed, also remove the changes that where made by that function
        maze[r][c] = true;
    }

    static void PathPrint(String p, boolean[][] maze, int r, int c, int[][] path, int step) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            path[r][c] = step;
            for(int[] arr : path){
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if (!maze[r][c]) {
            return;
        }

        // I am considering this block in my path
        maze[r][c] = false;
        path[r][c] = step;
        if (r < maze.length - 1) {
            PathPrint(p + 'D', maze, r + 1, c, path, step+1);
        }

        if (c < maze[0].length - 1) {
            PathPrint(p + 'R', maze, r, c + 1, path, step+1);
        }

        if (r > 0) {
            PathPrint(p + 'U', maze, r - 1, c, path, step+1);
        }

        if (c > 0) {
            PathPrint(p + 'L', maze, r, c - 1, path, step+1);
        }

        //this line is where the funtion will be over
        // so before the function gets removed, also remove the changes that where made by that function
        maze[r][c] = true;
        path[r][c] = 0;
    }
}


