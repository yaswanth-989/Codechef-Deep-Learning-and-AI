import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t_c_v=sc.nextInt();
		while(t_c_v--> 0){
		    int N = sc.nextInt();
		    String src =sc.next();
		    int X_core =0;
		    
		    for(int i =0;i<N;i++){
		        if(src.charAt(i) == '1'){
		            if(i>0 && src.charAt(i-1) == '1'){
		                X_core = X_core+2;
		            }else{
		                X_core = X_core+1;
		            }
		        }
		    }
		    System.out.println(X_core);
		}

	}
}
