import java.util.*;

public class first_last_reverse {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int arr[] = new int[a];
      for(int i=0;i<a;i++){
        arr[i]=sc.nextInt();
      }
      for(int i=0;i<a;i++){
        int temp=arr[0];
         arr[0]=arr[a-1];
        arr[a-1]=temp;
      
      System.out.print(arr[i]+" ");
      }
    }
}