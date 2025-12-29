import java.util.Scanner;
public class Arrayex {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter memory size");
        int n=sc.nextInt();
        int []num =new int[n];
        System.out.println("enter the value one by one");
        for(int i=0;i<n;i++)
        {
            num[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println(num[i]);
        }
        int abc[]={1,2,3,4,5};
        System.out.println(abc[1]);
        for(int i=0;i<abc.length;i++) {
            System.out.print(abc[i]);
        }
        for(int a:abc){
            System.out.print(a);
        }
    }
}
