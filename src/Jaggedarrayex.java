import java.util.Scanner;
public class Jaggedarrayex {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("no of students details:");
        int n =sc.nextInt();
        String[] name=new String[n];
        String skillset[][]=new String[n][];
        System.out.println("Enter students details one by one:");
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter name:");
            name[i]=sc.next();
            System.out.println("Enter how many skills:");
            int skill=sc.nextInt();
            skillset[i]=new String[skill];
            for(int j=0;j<skill;j++)
            {
                System.out.println("Enter skill name:");
                skillset[i][j]=sc.next();
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("name");
            System.out.println(name[i]);
            for(int j=0;j<n;j++)
            {
                System.out.println(skillset[i][j] +" ");
            }
            System.out.println();
        }

    }
}
