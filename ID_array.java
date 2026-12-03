
//printing 10 as size , get 5 input,print 5 
import java.util.Scanner;
public class ID_array{
public static void main(String[] args )

{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int[] arr =  new int[n];
int i;

System.out.println("Enter array elements:");
for(i=0;i<n;i++){

arr[i]=sc.nextInt();

}
System.out.println("printing an array elements:");
for(i=0;i<arr[i];i++){

System.out.print(arr[i] + " ");
}
}
}





/*
//printing 10 as size , get 5 input,print 10 
import java.util.Scanner;
public class ID_array{
public static void main(String[] args )

{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int[] arr =  new int[n];
int i;

System.out.println("Enter array elements:");
for(i=0;i<n;i++){

arr[i]=sc.nextInt();

}
System.out.println("printing an array elements:");
for(i=0;i<n;i++){

System.out.print(arr[i] + " ");
}
}
}

*/