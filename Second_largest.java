import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int arr[] = new int[a];
      for(int i=0;i<a;i++){
        arr[i] = sc.nextInt();
      }
      int large = Integer.MIN_VALUE;
      int sec = Integer.MIN_VALUE;
      for(int i=0;i<a;i++){
        if(arr[i]>large){
          sec = large;
          large = arr[i];
        }
        else if(arr[i]>sec && arr[i]!=large){
          sec=arr[i];
        }
        
      }
      if(sec==Integer.MIN_VALUE){
        System.out.print("No second largest");
      }
      else{
       System.out.print(sec);
    }
    }
}