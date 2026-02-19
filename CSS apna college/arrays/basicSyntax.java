import java.util.Scanner;
public class basicSyntax{
    public static void main(String args[]){
        int n=5;
        int[] arr=new int[5];
       arr[0]=100;
       arr[1]=30;
       arr[2]=20;
       arr[3]=10;
       arr[4]=60;
       //print arr
       System.out.print(arr[0]+" ");
       //update
       arr[0]=99;
       arr[0]+=10;
       System.out.println(arr[0]);
}
}