import java.util.Scanner;
public class minimumNmberOfDaysToMakeABouquet {
    public static void main(String[] args) {
        Scanner ak=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=ak.nextInt();
        int[] bloomDay=new int[n];
        System.out.print("Enter the values: ");
        for(int i=0;i<n;i++){
            bloomDay[i]=ak.nextInt();
        }
        System.out.print("Enter m (bouquet): ");
        long m=ak.nextInt();
        
        System.out.print("Enter k (flowers): ");
        long k=ak.nextInt();

        minimumNmberOfDaysToMakeABouquet obj=new  minimumNmberOfDaysToMakeABouquet();
        int ans=obj.minDays(bloomDay, m ,k);
        System.out.println("The Mininum days are: "+ans);
        

    }
    
    public int minDays(int[] bloomDay, long m, long k) {
        if(bloomDay.length<(k*m)) return -1;
        int l=bloomDay[0];
        int h=bloomDay[0];
        for(int min:bloomDay){
            if(min<l){
                l=min;
            }
        }
        for(int max:bloomDay){
            if(max>h){
                h=max;
            }
        }

        while(l<=h){
            int mid=(l+h)/2;
            boolean ans=containOrNot( bloomDay, mid,m,k );
            if(ans==true){
                h=mid-1;
            }
            else{
                l=mid+1;
            }  
        }
        return l;
    }
    private boolean containOrNot(int[] bloomDay,int mid,long m, long k){
        int cnt=0;
        int noOfBag=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                cnt++;
            }
            else{
                noOfBag+=(cnt/k);
                cnt=0;
            }
        }
        noOfBag+=(cnt/k);
         return noOfBag>=m;
    }

}
