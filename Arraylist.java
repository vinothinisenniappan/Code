import java.util.*;
public class Arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        ArrayList<Integer> ar = new ArrayList<>();
        for(int i=0;i<a;i++){
            ar.add(sc.nextInt());
        }
        for(int i=0;i<a;i++){
          System.out.print(ar.get(i)+" ");
        }
    }
}