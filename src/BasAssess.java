import java.util.*;
public class BasAssess {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int c;
        int b1=0;
        int b2=0;
        int b3=0;
        do {
            System.out.println("1:block1,2:block2,3:block 3");
            System.out.println("enter your choice ");
            int a=sc.nextInt();
            switch(a)
            {
                case 1:
                    if(b1==0) {
                        System.out.println("block 1");
                        b1 = 1;
                    }
                    else
                        {
                            System.out.println("already visited");
                        }
                    break;
                case 2:
                    if(b2==0) {
                        System.out.println("block 2");
                        b2=1;
                    }
                    else {
                        System.out.println("already visited 2");
                    }
                    break;
                case 3:
                    if(b3==0) {
                        System.out.println("block 3");
                        b3 = 1;
                    }
                    else
                        {
                            System.out.println("already visited 3");
                        }
                    break;
                default:
                    System.out.println("wrong block");
                    break;
            }
            System.out.println("Do you want to continue? 1 -> yes , 0 -> no");
            c=sc.nextInt();
        }while(b1+b2+b3<3);
        System.out.println("all visited");

    }
}
