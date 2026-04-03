import java.util.Scanner;
public class nonrepele
{
    static void nonrep(int l[],int n){
        int i,j;
        for (i=0;i< n;i++){
            for (j=0;j<n;j++){
                if(i!=j && l[i] == l[j]){
                    break;
                }
            }
                if( j==n){
                  System.out.println("The non repeating element ="+l[i]);
                  break;
                }
            }
        }
    
    
    public static void main(String args[])
    {   
        Scanner sc = new Scanner (System.in);
       int i,n;
       System.out.print("Enter the limit of the list= ");
       n =sc.nextInt();
       System.out.println();
       int l [] = new int [n];
       for (i=0;i<n;i++){
           System.out.print("Enter the element =");
           l[i]=sc.nextInt();
       } 
       nonrep(l,n);
       }
       
}