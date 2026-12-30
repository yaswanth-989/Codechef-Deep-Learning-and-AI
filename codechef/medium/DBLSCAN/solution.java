import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner S_c = new Scanner(System.in);
		long t = S_c.nextInt();
		while(t--> 0){
		    int n_o = S_c.nextInt();
		    long x_T = S_c.nextInt();
		    long []ar = new long[n_o];
		    long st=0;
		    for(int i =0;i<n_o;i++){
		        ar[i]=S_c.nextLong();
		        st = st+ar[i];
		    }
		    long D_ = x_T -st;
		    int cr=0;
		    for(int i =0;i<n_o;i++){
		        if(ar[i] ==D_){
		            cr++;
		        }
		    }
		    if(cr == 1){
		        System.out.println("YES");
		    }else{
		        System.out.println("NO");
		    }
		    
		}

	}
}
