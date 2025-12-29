public class Operaex {
    public static void main(String[] args) {
        int a=10;
        int b=20;
        System.out.println(a+b);//arit
        System.out.println(a==b);//rela
        System.out.println(a>b);//rela
        a+=10;//assign
        System.out.println(a);
        System.out.println(a>5 && b>10);//logical
        System.out.println(a>10 || b<50);
        int c=5;
        int d=6;
        System.out.println(c&d);//bitwise
        System.out.println(c|d);
        System.out.println(c>>2);
        System.out.println(d<<2);
        boolean f=a>10?true:false;
        System.out.println(f);

    }
}
