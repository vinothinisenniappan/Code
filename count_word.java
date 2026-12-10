import java.util.*;

public class count_word {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
       String s = sc.nextLine();
       String[] a = s.split("\\s+");
       int count=0;
       for(int  i=0;i<a.length;i++){
        count+=1;
        
       }
       System.out.println(count);
    }
}