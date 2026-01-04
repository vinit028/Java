public class Shortest_Path {

    public static float shortestPath(String path) {
        int x=0, y=0;
        for(int i=0; i<path.length(); i++) {
            char dir = path.charAt(i);

            if (dir == 'S') {
                y--; //south
            } else if (dir == 'N'){
                y++; //north
            } else if (dir == 'W'){
                x--; //west
            } else  {
                x++; //east
            }
        }

        int x2 = x*x;
        int y2 = y*y;
        return (float)Math.sqrt(x2 + y2);
    }

    public static void main(String[] args) {
        String path = "WNEENESENNN";
        System.out.println(shortestPath(path));
    }
}
