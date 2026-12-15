import java.util.*;

public class word_reverse {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String a = sc.nextLine();
      String[] ch = a.split(" ");
      for(int i=ch.length-1;i>=0;i--){
        System.out.print(ch[i]+" ");
      }
    }
}