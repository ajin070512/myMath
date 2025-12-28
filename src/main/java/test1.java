import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        MyMath myMath = new MyMath();
        Scanner stdin = new Scanner(System.in);
        int choice = 1;
        int n = 0,m = 0,p = 0;
        long x = 0,y = 0;
        while(choice != 0) {
            System.out.println("\n\nWelcome!");
            Menu menu = new Menu();
            menu.showMenu();
            choice = stdin.nextInt();
            switch(choice){
                case 1 :
                    System.out.println("请输入n的值：");
                    n=stdin.nextInt();
                    long sum = myMath.getSum(n);
                    System.out.println("1+2+...+n="+sum);
                    System.out.println("\n\n");
                    break;
                case 2 :
                    System.out.println("请输入n的值：");
                    n =  stdin.nextInt();
                    long product = myMath.getProduct(n);
                    System.out.println("1*2*...*n="+product);
                    System.out.println("\n\n");
                    break;
                case 3 :

                    System.out.println("请输入x和y的值：x,y");
                    x = stdin.nextInt();
                    y = stdin.nextInt();
                    long maxValue = myMath.maxValue(x,y);
                    System.out.println("最大值maxValue="+maxValue);
                    System.out.println("\n\n");
                    break;
                case 4 :
                    System.out.println("请输入p的值：p=");
                    p = stdin.nextInt();
                    n = myMath.getN(p);
                    System.out.println("最小n值为："+n);
                    System.out.println("\n\n");
                    break;
                case 5 : {
                    System.out.println("请输入m和n的值：");
                    m = stdin.nextInt();
                    n = stdin.nextInt();
                    int greatCd = myMath.GreatCd(m,n);
                    System.out.println("最大公约数为："+greatCd);
                    System.out.println("最小公倍数为："+m*n/greatCd);
                    System.out.println("\n\n");
                    break;
                }
                case 6 :
                    System.out.println("请输入范围：");
                    m = stdin.nextInt();
                    n = stdin.nextInt();
                    myMath.getPrime(m,n);
                    System.out.println("\n\n");
                   break;


            }
        }
        if(choice == 0){
            System.out.println("Good Bye!");
        }
    }
}
