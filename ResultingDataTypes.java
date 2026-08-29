public class ResultingDataTypes {
public static void main(String[] args) {
    int i = 78;
    // int a = i++; // first b is assigned i (56) then i is incremented
    int j = 67;
int c = ++j; 
// first j is incremented then c is assigned j (68)
int y = 8;
System.out.println(++y*8);
int d = 8;
System.out.println(d++*8);
}    
}
