//problem number 1838
import java.util.Arrays;
import java.util.Scanner;
class frequencyofnumber{
    public static void main(String[] args){
        int [] b={1,5,3,6,7} ;
        System.out.println(func(b,5));
        
    }
    private static int func(int[] n,int k){
        Arrays.sort(n);
        int l=0;int res=0;int total=0;
        for(int i=0;i<n.length;i++){
            total+=n[i];
            while((long) n[i]*(i-l+1)-k >total){
                total-=n[l];
                l++;
            }
            res=Math.max(res,i-l+1);

        }

    return res;
    }
}