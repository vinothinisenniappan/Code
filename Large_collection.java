import java.util.*;

public class Large_collection {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int l = Integer.MIN_VALUE;
      ArrayList<Integer> ar = new ArrayList<>();
      for(int i=0;i<a;i++){
        ar.add(sc.nextInt());
      }
      for(int i=0;i<a;i++){
        if(ar.get(i)>l){
          l=Math.max(l,ar.get(i));
        }
      }
      System.out.print(l);
    }
}