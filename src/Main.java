

import java.util.Arrays;
class Main{
 static void check(){
     int[] coins={1,2,5,10};
     int amount=19;
     Arrays.sort(coins);
     int target=amount;
     for(int i=coins.length-1;i>=0;i--){
         while(target>=coins[i]){
             target-=coins[i];
             System.out.println(coins[i]+"     ");}

         }

     }


    public static void main(String[] args) {
        Main.check();
    }}