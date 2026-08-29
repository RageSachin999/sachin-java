/**
 * Multidimensional_array
 */
public class Multidimensional_array {
public static void main(String[] args) {
    int [][] room;
    room = new int [2][3];
    room[0][0] = 101;
    room[0][1] = 102;
    room[0][2] = 103;
    room[1][0] = 201;
    room[1][1] = 202;
    room[1][2] = 203;
    for(int i=0; i<room.length; i++){
        for(int j=0; j<room[i].length; j++){
        System.out.print(room[i][j]);
        System.out.print(" ");
        }
        System.out.println("");
    }
}
}
    
