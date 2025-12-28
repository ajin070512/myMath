public class MyMath {
    public  long getSum(int n){
        long sum=0;
        for(int i = 1;i<n+1;i++){
            sum+=i;
        }
        return  sum;
    }
    public long getProduct(int n){
        long product = 1;
        for(int i = 1;i<n+1;i++){
            product *= i;
        }
        return  product;
    }
    public long maxValue(long x,long y){
        if(x>y){
            return x;
        }else if(x<y){
            return y;
        }else{
            return 0;
        }
    }
    public int getN(int p){
        int results = 0;
        int n;
        for(int i = 1;;i++){
            results = results + i;
            if(results >= p){
                n = i;
                break;
            }
        }
        return n;
    }
    public int GreatCd(int x,int y){
        int n = 0;
        for(int i = x;i >0;i--){
            if(x % i==0){
                if(y % i==0){
                    n = i;
                    break;
                }
            }
        }
        return  n;
    }
    public void getPrime(int x,int y){
        System.out.println(x+"至"+y+"之间的素数有：");
        for(int i = x;i<=y;i++){
            int j=0;
            for(j = 2;j<i;j++){
                if(i%j==0){
                    break;
                }
            }
            if(j==i){
                System.out.print(i + "\t");
            }
        }
    }


}
