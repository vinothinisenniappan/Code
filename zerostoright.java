import java.util.*;

public class zerostoright {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int arr[] = new int[a];
      for(int i=0;i<a;i++){
        arr[i]=sc.nextInt();
      }
      int l=0;
      
      for(int i=0;i<a;i++){
        if(arr[i]!=0){
          int temp=arr[l];
          arr[l]=arr[i];
          arr[i]=temp;
          l++;
        }
       
      }
        for(int i=0;i<a;i++){
       System.out.print(arr[i]+" ");
        }
    }
}