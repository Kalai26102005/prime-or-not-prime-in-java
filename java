import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner a=new Scanner(System.in);
        int b=a.nextInt();
        int count =0;
        for(int i=2;i*i<=b;i++){
            if(b%2==0){
                count=1;
                break;
            }
        }
        System.out.print((count==0)?"Prime":"Not Prime");
    }
}
