package pwdvalidation;

public class Validate {
 public static boolean ValidatePass(String pass)
 {
	            try {
			             boolean checkchar=false;
			           	 boolean checknum=false;
			           	 boolean checkspe=false;
			           	 for(int i=0;i<pass.length();i++)
			           	 {
			           		  if(pass.charAt(i)>='A' && pass.charAt(i)<='Z') 
			           		  {
			           			  checkchar=true;
			           		  }
			           		  
			           		  if(pass.charAt(i)>='0' && pass.charAt(i)<='9')
			           		  {
			           			  checknum=true;
			           		  }
			           		  if(pass.charAt(i)=='#' || pass.charAt(i)=='@'||pass.charAt(i)=='$'||pass.charAt(i)=='%')
			           		  {
			           			  checkspe=true;
			           		  }
			           	 }
			           	 if(checkchar && checknum && checkspe)
			           	 {
			           		 return true;
			           	 }
			           	 else
			           	 {
			           		 throw new InvalidPasswordException();
			           	 }
	            } catch(InvalidPasswordException e)
	            {
	            	System.out.println(e.toString());
	            	return false;
	            }
 }
}

